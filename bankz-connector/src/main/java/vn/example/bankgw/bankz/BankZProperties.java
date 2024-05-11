package vn.example.bankgw.bankz;

import org.springframework.boot.context.properties.ConfigurationProperties;

/** Tham số gọi ngân hàng Z, đọc từ application.properties (tiền tố bankz). */
@ConfigurationProperties(prefix = "bankz")
public class BankZProperties {

    private String baseUrl;
    private String merchantId;
    /** Số request mỗi giây tối đa gửi sang ngân hàng Z cho một merchant. */
    private int maxTps;
    private int readTimeoutMs;
    private int connectTimeoutMs;

    public String getBaseUrl() {
        return baseUrl;
    }

    public void setBaseUrl(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    public String getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(String merchantId) {
        this.merchantId = merchantId;
    }

    public int getMaxTps() {
        return maxTps;
    }

    public void setMaxTps(int maxTps) {
        this.maxTps = maxTps;
    }

    public int getReadTimeoutMs() {
        return readTimeoutMs;
    }

    public void setReadTimeoutMs(int readTimeoutMs) {
        this.readTimeoutMs = readTimeoutMs;
    }

    public int getConnectTimeoutMs() {
        return connectTimeoutMs;
    }

    public void setConnectTimeoutMs(int connectTimeoutMs) {
        this.connectTimeoutMs = connectTimeoutMs;
    }
}


// == ghi chú thay đổi ==
// - Thêm metric độ trễ gọi ngân hàng Z
// - Ghi chú tham số kết nối ngân hàng Z
