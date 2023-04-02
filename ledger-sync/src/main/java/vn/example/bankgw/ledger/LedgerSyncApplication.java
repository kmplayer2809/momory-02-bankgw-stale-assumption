package vn.example.bankgw.ledger;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

/** Ứng dụng đồng bộ giao dịch ngân hàng Z sang sổ cái. */
@SpringBootApplication
@EnableScheduling
public class LedgerSyncApplication {

    public static void main(String[] args) {
        SpringApplication.run(LedgerSyncApplication.class, args);
    }
}
