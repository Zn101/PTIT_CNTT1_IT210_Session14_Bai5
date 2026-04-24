package btvn.it210_ss14_ex5;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.annotation.Propagation;

@Service
public class AuditLogService {

    private final LogRepository logRepo;

    public AuditLogService(LogRepository logRepo) {
        this.logRepo = logRepo;
    }

    /**
     * SỬ DỤNG REQUIRES_NEW:
     * Spring sẽ tạm dừng (suspend) giao dịch mua hàng hiện tại, tạo ra một giao dịch HOÀN TOÀN MỚI.
     * Dù giao dịch mua hàng có bị Rollback, log lỗi lưu trong hàm này vẫn được Commit thành công.
     */
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void saveLog(Long userId, String message) {
        TransactionHistory log = new TransactionHistory();
        log.setUserId(userId);
        log.setMessage(message);
        log.setCreatedAt(LocalDateTime.now());

        logRepo.save(log);
    }
}
