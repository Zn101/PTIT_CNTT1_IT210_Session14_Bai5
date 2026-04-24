package btvn.it210_ss14_ex5;
import org.springframework.stereotype.Component;

import java.util.InputMismatchException;
import java.util.Scanner;

@Component
public class ConsoleUI {
    private final PaymentService paymentService = new PaymentService();
    private final Scanner scanner = new Scanner(System.in);

    public void start() {
        while (true) {
            System.out.println("\n=== HỆ THỐNG RIKKEI FLASH-PAYMENT ===");
            System.out.println("1. Nạp tiền vào ví");
            System.out.println("2. Xem danh sách sản phẩm & Tồn kho");
            System.out.println("3. Thanh toán đơn hàng đa bên (Multi-Vendor)");
            System.out.println("4. Thống kê doanh thu Vendor");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");

            try {
                int choice = scanner.nextInt();
                switch (choice) {
                    case 1: handleTopUp(); break;
                    case 2: showProducts(); break;
                    case 3: handleCheckout(); break;
                    case 4: showStats(); break;
                    case 0:
                        System.out.println("Cảm ơn bạn đã sử dụng dịch vụ!");
                        System.exit(0);
                    default:
                        System.out.println("Lựa chọn không hợp lệ, vui lòng nhập từ 0-4.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Lỗi: Vui lòng chỉ nhập số nguyên!");
                scanner.nextLine(); // Clear bộ đệm chống lặp vô hạn
            } catch (Exception e) {
                System.out.println("Lỗi hệ thống: " + e.getMessage());
            }
        }
    }

    // Các hàm handle... viết logic gọi Service ở đây
}
