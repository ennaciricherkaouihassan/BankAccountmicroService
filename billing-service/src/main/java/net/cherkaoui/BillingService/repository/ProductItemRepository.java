package net.cherkaoui.BillingService.repository;

import net.cherkaoui.BillingService.entities.ProductItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductItemRepository extends JpaRepository<ProductItem, Long> {
}
