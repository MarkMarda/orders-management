package marda.apps.api_orders_management.business.domain.services;

import marda.apps.api_orders_management.model.ProductoResponse;

import java.util.List;
import java.util.Optional;

public interface ProductService {
    List<ProductoResponse> getProducts();
    Optional<ProductoResponse> getProduct(Integer id);
}
