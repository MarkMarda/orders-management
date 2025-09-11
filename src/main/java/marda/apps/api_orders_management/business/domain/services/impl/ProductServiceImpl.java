package marda.apps.api_orders_management.business.domain.services.impl;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import marda.apps.api_orders_management.business.data.repositories.ProductRepository;
import marda.apps.api_orders_management.business.domain.mappers.ProductMapper;
import marda.apps.api_orders_management.business.domain.services.ProductService;
import marda.apps.api_orders_management.model.ProductoResponse;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
//@AllArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public ProductServiceImpl(ProductRepository productRepository, ProductMapper productMapper) {
        this.productRepository = productRepository;
        this.productMapper = productMapper;
    }


    @Override
    public List<ProductoResponse> getProducts() {
        return productRepository
                .findAll()
                .stream()
                .map(productMapper::toResponse)
                .toList();
    }

    @Override
    public Optional<ProductoResponse> getProduct(Integer id) {
        return productRepository
                .findById(id)
                .map(productMapper::toResponse);
    }
}
