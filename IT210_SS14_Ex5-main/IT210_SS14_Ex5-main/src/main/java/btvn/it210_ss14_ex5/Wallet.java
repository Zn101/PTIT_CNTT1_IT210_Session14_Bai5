package btvn.it210_ss14_ex5;

import javax.persistence.*;

@Entity
@Table(name = "wallets")
public class Wallet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId; // Liên kết với bảng User (nếu có)
    private double balance; // Số dư

    // Khóa lạc quan chống nạp/trừ tiền đồng thời gây sai số dư
    @Version
    private Long version;

    // Getters và Setters...
}
