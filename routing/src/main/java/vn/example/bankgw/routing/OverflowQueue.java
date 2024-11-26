package vn.example.bankgw.routing;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import vn.example.bankgw.bankz.BankZClient;

/** Hàng đợi cho lệnh vượt quota bankz.max-tps: gửi dần khi ngân hàng Z còn quota, không nâng TPS. */
@Component
public class OverflowQueue {

    public record Pending(String requestId, String orderId, long amountVnd) {
    }

    private final BlockingQueue<Pending> queue;
    private final BankZClient bankZ;

    public OverflowQueue(BankZClient bankZ, @Value("${routing.overflow-capacity}") int capacity) {
        this.bankZ = bankZ;
        this.queue = new ArrayBlockingQueue<>(capacity);
    }

    /** false khi hàng đợi đầy: caller trả lỗi cho khách thử lại sau. */
    public boolean offer(Pending p) {
        return queue.offer(p);
    }

    @Scheduled(fixedDelay = 200)
    public void drain() {
        Pending p;
        while ((p = queue.peek()) != null) {
            try {
                bankZ.charge(p.requestId(), p.orderId(), p.amountVnd());
            } catch (BankZClient.BusyException e) {
                return; // hết quota giây này, lượt sau gửi tiếp
            } catch (RuntimeException e) {
                // lỗi khác: bỏ khỏi hàng đợi, trạng thái lệnh do job đối soát xử lý
            }
            queue.poll();
        }
    }
}
