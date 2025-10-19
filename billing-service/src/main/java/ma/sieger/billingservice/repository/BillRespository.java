package ma.sieger.billingservice.repository;

import ma.sieger.billingservice.entities.Bill;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BillRespository extends JpaRepository<Bill, Long> {
}