package vn.example.bankgw.routing;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.context.annotation.PropertySource;
import org.springframework.scheduling.annotation.EnableScheduling;

/** Ứng dụng cổng thanh toán: routing + bankz-connector. */
@SpringBootApplication(scanBasePackages = "vn.example.bankgw")
@ConfigurationPropertiesScan("vn.example.bankgw")
@PropertySource("classpath:routing.properties")
@EnableScheduling
public class GatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(GatewayApplication.class, args);
    }
}


// == ghi chú thay đổi ==
// - Refactor PaymentRouter cho dễ test
