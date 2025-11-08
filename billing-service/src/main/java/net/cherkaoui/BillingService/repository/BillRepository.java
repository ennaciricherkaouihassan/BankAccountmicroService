package net.cherkaoui.BillingService.repository;

import net.cherkaoui.BillingService.entities.Bill;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BillRepository  extends JpaRepository<Bill, Long> {
}
