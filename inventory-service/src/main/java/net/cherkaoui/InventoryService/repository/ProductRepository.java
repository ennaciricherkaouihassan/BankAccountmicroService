package net.cherkaoui.InventoryService.repository;

import net.cherkaoui.InventoryService.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource
public interface ProductRepository extends JpaRepository<Product,String> {
}
