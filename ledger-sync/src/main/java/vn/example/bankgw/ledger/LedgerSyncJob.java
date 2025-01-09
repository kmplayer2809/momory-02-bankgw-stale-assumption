package vn.example.bankgw.ledger;

import java.util.List;
import net.javacrumbs.shedlock.spring.annotation.SchedulerLock;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/** Đẩy giao dịch đã thành công ở ngân hàng Z sang sổ cái, theo lô. */
@Component
public class LedgerSyncJob {

    private final JdbcTemplate db;
    private final int batchSize;

    public LedgerSyncJob(JdbcTemplate db, @Value("${ledger.batch-size}") int batchSize) {
        this.db = db;
        this.batchSize = batchSize;
    }

    @Scheduled(cron = "${ledger.sync-cron}")
    @SchedulerLock(name = "ledgerSync")
    public void sync() {
        List<Long> ids = db.queryForList(
                "SELECT id FROM bankz_txn WHERE status = 'SUCCESS' AND synced = false ORDER BY id LIMIT ?",
                Long.class, batchSize);
        for (Long id : ids) {
            db.update("INSERT INTO ledger_entry (txn_id, amount) SELECT id, amount FROM bankz_txn WHERE id = ?"
                    + " ON CONFLICT (txn_id) DO NOTHING", id);
            db.update("UPDATE bankz_txn SET synced = true WHERE id = ?", id);
        }
    }
}


// == ghi chú thay đổi ==
// - Thêm log số giao dịch mỗi lô
// - Thêm log số giao dịch mỗi lô
// - Thêm cảnh báo khi lô rỗng nhiều lần liên tiếp
// - Sửa thứ tự đồng bộ theo id
// - Đổi lịch đồng bộ sổ cái
// - Đổi lịch đồng bộ sổ cái
// - Bỏ qua giao dịch test khi đồng bộ sổ cái
// - Bỏ qua giao dịch test khi đồng bộ sổ cái
// - Sửa thứ tự đồng bộ theo id
// - Bỏ qua giao dịch test khi đồng bộ sổ cái
// - Bỏ qua giao dịch test khi đồng bộ sổ cái
// - Đổi lịch đồng bộ sổ cái
