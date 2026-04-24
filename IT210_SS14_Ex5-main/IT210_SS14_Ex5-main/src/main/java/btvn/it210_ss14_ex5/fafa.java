package btvn.it210_ss14_ex5;

import org.springframework.stereotype.Repository;

@Repository
public interface WalletRepository extends JpaRepository<Wallet, Long> {
    Wallet findByUserId(Long userId);
}

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
}

@Repository
public interface VendorRepository extends JpaRepository<Vendor, Long> {
}

@Repository
public interface LogRepository extends JpaRepository<TransactionHistory, Long> {
}
