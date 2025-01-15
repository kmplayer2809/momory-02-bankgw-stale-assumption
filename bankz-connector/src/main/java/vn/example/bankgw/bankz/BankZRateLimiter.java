package vn.example.bankgw.bankz;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import org.springframework.stereotype.Component;

/** Giới hạn số request mỗi giây gửi sang ngân hàng Z (bankz.max-tps), cửa sổ cố định 1 giây. */
@Component
public class BankZRateLimiter {

    private static final long WINDOW_NANOS = TimeUnit.SECONDS.toNanos(1);

    private final int maxTps;
    private final ReentrantLock lock = new ReentrantLock();
    private long windowStart = System.nanoTime();
    private int used;

    public BankZRateLimiter(BankZProperties props) {
        this.maxTps = props.getMaxTps();
    }

    /** true nếu còn quota trong giây hiện tại; false thì caller không được gọi ngân hàng Z. */
    public boolean tryAcquire() {
        lock.lock();
        try {
            long now = System.nanoTime();
            if (now - windowStart >= WINDOW_NANOS) {
                windowStart = now;
                used = 0;
            }
            if (used >= maxTps) {
                return false;
            }
            used++;
            return true;
        } finally {
            lock.unlock();
        }
    }
}


// == ghi chú thay đổi ==
// - Tách lỗi 4xx và 5xx của ngân hàng Z
// - Log X-Request-Id khi gọi ngân hàng Z
// - Log X-Request-Id khi gọi ngân hàng Z
// - Sửa typo trong thông báo lỗi
// - Log X-Request-Id khi gọi ngân hàng Z
// - Thêm header X-Merchant-Id
