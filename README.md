# bankgw

Cổng thanh toán của ví qua ngân hàng Z (demo cho MoMory): Spring Boot 3, Maven đa module.

> **MoMory · case 02: tri thức có test như code.** Lịch sử repo (commit, PR, issue) là hư cấu. Sale 11.11/2024, nâng
> `bankz.max-tps` từ 50 lên 120 làm ngân hàng Z khoá merchant 2 giờ (INC-2024-031) vì hợp đồng chỉ cho 50 TPS mỗi
> merchant, nên phải revert về 50. ADR-007 giữ `bankz.read-timeout-ms=8000` vì p99 của ngân hàng Z là 6,5 giây:
> timeout thấp hơn thì giao dịch thành công bị coi là lỗi rồi retry, khách bị trừ tiền hai lần. Hai lý do này thành
> bản ghi có giả định kiểm tra được (file, khoá, giá trị), giống một test.
>
> - `demo/max-tps-80` (`bankz.max-tps` 50 → 80): MoMory comment sự cố INC-2024-031 và "bản ghi bị PR này làm lỗi
>   thời"; bản ghi trong app thành "có thể lỗi thời". **Đóng** PR không merge: tối đa 30 giây sau bản ghi về
>   "đã xác minh".
> - `demo/read-timeout-5000` (`bankz.read-timeout-ms` 8000 → 5000): MoMory comment lý do ADR-007 bị PR làm lỗi thời.
>   Nếu **merge**, bản ghi giữ trạng thái lỗi thời chờ người cập nhật.

| Module | Nội dung |
| --- | --- |
| `bankz-connector` | client gọi API ngân hàng Z, giới hạn TPS, timeout (`application.properties`) |
| `routing` | chọn ngân hàng cho lệnh thanh toán, hàng đợi khi vượt quota |
| `ledger-sync` | job đồng bộ giao dịch thành công sang sổ cái |
