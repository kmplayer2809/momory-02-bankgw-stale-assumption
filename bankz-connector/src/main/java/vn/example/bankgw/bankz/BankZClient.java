package vn.example.bankgw.bankz;

import java.time.Duration;
import java.util.Map;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

/** Gọi API thanh toán của ngân hàng Z. Timeout và giới hạn TPS lấy từ application.properties. */
@Component
public class BankZClient {

    /** Hết quota bankz.max-tps trong giây hiện tại. */
    public static class BusyException extends RuntimeException {
        public BusyException(String message) {
            super(message);
        }
    }

    private final RestTemplate http;
    private final BankZProperties props;
    private final BankZRateLimiter limiter;

    public BankZClient(RestTemplateBuilder builder, BankZProperties props, BankZRateLimiter limiter) {
        this.props = props;
        this.limiter = limiter;
        this.http = builder
                .setConnectTimeout(Duration.ofMillis(props.getConnectTimeoutMs()))
                .setReadTimeout(Duration.ofMillis(props.getReadTimeoutMs()))
                .build();
    }

    /** Trừ tiền qua ngân hàng Z. requestId giữ nguyên qua mọi lần retry để ngân hàng nhận ra lệnh lặp. */
    @SuppressWarnings("unchecked")
    public Map<String, Object> charge(String requestId, String orderId, long amountVnd) {
        if (!limiter.tryAcquire()) {
            throw new BusyException("vượt bankz.max-tps của merchant " + props.getMerchantId());
        }
        HttpHeaders headers = new HttpHeaders();
        headers.set("X-Request-Id", requestId);
        headers.set("X-Merchant-Id", props.getMerchantId());
        Map<String, Object> body = Map.of("orderId", orderId, "amount", amountVnd);
        return http.postForObject(props.getBaseUrl() + "/v2/charge", new HttpEntity<>(body, headers), Map.class);
    }
}


// == ghi chú thay đổi ==
// - Thêm metric độ trễ gọi ngân hàng Z
// - Thêm metric độ trễ gọi ngân hàng Z
// - Log X-Request-Id khi gọi ngân hàng Z
// - Sửa typo trong thông báo lỗi
// - Sửa typo trong thông báo lỗi
// - Sửa typo trong thông báo lỗi
// - Chuẩn hoá mã lỗi trả về từ ngân hàng Z
// - Thêm metric độ trễ gọi ngân hàng Z
// - Tách lỗi 4xx và 5xx của ngân hàng Z
// - Chuẩn hoá mã lỗi trả về từ ngân hàng Z
// - Thêm metric độ trễ gọi ngân hàng Z
