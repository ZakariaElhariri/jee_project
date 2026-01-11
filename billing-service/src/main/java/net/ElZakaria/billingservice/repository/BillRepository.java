package net.ElZakaria.billingservice.repository;

import net.ElZakaria.billingservice.entities.Bill;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BillRepository  extends JpaRepository<Bill, Long> {
}
