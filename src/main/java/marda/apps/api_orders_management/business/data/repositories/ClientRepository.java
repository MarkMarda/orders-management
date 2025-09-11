package marda.apps.api_orders_management.business.data.repositories;

import marda.apps.api_orders_management.business.data.model.entities.ClientEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<ClientEntity, Integer> {
}
