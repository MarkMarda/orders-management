package marda.apps.api_orders_management.business.data.repositories;

import marda.apps.api_orders_management.business.data.model.entities.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<ProductEntity, Integer> {
}
