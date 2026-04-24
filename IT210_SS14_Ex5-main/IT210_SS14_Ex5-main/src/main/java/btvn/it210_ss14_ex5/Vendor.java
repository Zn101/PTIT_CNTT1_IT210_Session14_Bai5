package btvn.it210_ss14_ex5;

import jakarta.persistence.*;

@Entity
@Table(name = "vendors")
public class Vendor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String vendorName;
    private double revenue; // Tổng doanh thu của Vendor

    // Khóa lạc quan bảo vệ doanh thu khi nhiều người cùng mua hàng của 1 Vendor
    @Version
    private Long version;

    // Getters và Setters...
}
