package btvn.it210_ss14_ex5;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.annotation.Propagation;

import java.util.List;

@Service
public class PaymentService {

    private final ProductRepository productRepo;
    private final WalletRepository walletRepo;
    private final VendorRepository vendorRepo;
    private final AuditLogService auditLogService;

    // Tiêm phụ thuộc qua Constructor
    public PaymentService(...) { ... }

    /**
     * Giao dịch TỔNG: Nếu bất kỳ 1 Vendor nào lỗi, toàn bộ đơn hàng (các Vendor khác + Ví user) bị Rollback.
     */
    @Transactional(propagation = Propagation.REQUIRED, rollbackFor = Exception.class)
    public void processMultiVendorCheckout(Long userId, List<CartItem> cartItems) {
        try {
            // 1. Lấy và kiểm tra ví người dùng
            Wallet userWallet = walletRepo.findByUserId(userId);
            double totalAmount = calculateTotal(cartItems);

            if (userWallet.getBalance() < totalAmount) {
                throw new RuntimeException("Số dư ví không đủ để thanh toán!");
            }

            // 2. Trừ tiền ví User trước (Lưu ý: chưa thực sự ghi xuống DB cho đến khi commit)
            userWallet.setBalance(userWallet.getBalance() - totalAmount);
            walletRepo.save(userWallet);

            // 3. Duyệt qua từng sản phẩm (thuộc các Vendor khác nhau)
            for (CartItem item : cartItems) {
                Product product = productRepo.findById(item.getProductId())
                        .orElseThrow(() -> new RuntimeException("Không tìm thấy SP"));

                if (product.getStock() < item.getQuantity()) {
                    // Nếu lỗi ở đây, RuntimeException sẽ ném ra ngoài,
                    // kích hoạt Rollback cho toàn bộ hàm này (Tiền user được trả lại)
                    throw new RuntimeException("Sản phẩm '" + product.getName() + "' đã hết hàng!");
                }

                // Trừ kho SP (Có @Version bảo vệ Optimistic Lock)
                product.setStock(product.getStock() - item.getQuantity());
                productRepo.save(product);

                // Cộng tiền cho Vendor
                Vendor vendor = product.getVendor();
                vendor.setRevenue(vendor.getRevenue() + (product.getPrice() * item.getQuantity()));
                vendorRepo.save(vendor);
            }

            // 4. Ghi log thành công (Transaction mới)
            auditLogService.saveLog(userId, "Thanh toán thành công đơn hàng: " + totalAmount);
            System.out.println("Giao dịch thành công! Đã thanh toán cho các Vendor.");

        } catch (Exception e) {
            // BẪY DỮ LIỆU: Kể cả khi Rollback, ta vẫn MỐN LƯU LẠI log lỗi vào Database
            auditLogService.saveLog(userId, "Giao dịch thất bại. Lý do: " + e.getMessage());

            // Ném exception lại để Spring biết mà Rollback Transaction của hàm processMultiVendorCheckout
            throw e;
        }
    }
}
