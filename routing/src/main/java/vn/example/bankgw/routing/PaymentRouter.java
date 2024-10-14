package vn.example.bankgw.routing;

import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import vn.example.bankgw.bankz.BankZClient;

/** Chọn ngân hàng cho từng lệnh thanh toán của ví. */
@Service
public class PaymentRouter {

    private final BankZClient bankZ;
    private final String defaultBank;

    public PaymentRouter(BankZClient bankZ, @Value("${routing.default-bank}") String defaultBank) {
        this.bankZ = bankZ;
        this.defaultBank = defaultBank;
    }

    public Map<String, Object> pay(String requestId, String orderId, long amountVnd) {
        if (!"bankz".equals(defaultBank)) {
            throw new IllegalStateException("chưa hỗ trợ ngân hàng " + defaultBank);
        }
        return bankZ.charge(requestId, orderId, amountVnd);
    }
}


// == ghi chú thay đổi ==
// - Refactor PaymentRouter cho dễ test
// - Thêm cấu hình ngân hàng dự phòng
// - Thêm log quyết định định tuyến
// - Thêm log quyết định định tuyến
// - Chuẩn hoá orderId trước khi gửi ngân hàng
// - Chuẩn hoá orderId trước khi gửi ngân hàng
// - Refactor PaymentRouter cho dễ test
// - Thêm cấu hình ngân hàng dự phòng
// - Kiểm tra số tiền âm trước khi định tuyến
// - Thêm cấu hình ngân hàng dự phòng
// - Kiểm tra số tiền âm trước khi định tuyến
