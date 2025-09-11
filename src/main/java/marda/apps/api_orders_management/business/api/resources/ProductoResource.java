package marda.apps.api_orders_management.business.api.resources;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import marda.apps.api_orders_management.api.ProductosApi;
import marda.apps.api_orders_management.business.domain.services.ProductService;
import marda.apps.api_orders_management.model.ProductoResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@Slf4j
@RestController
//@AllArgsConstructor
public class ProductoResource implements ProductosApi {
    private final ProductService productService;

    public ProductoResource(ProductService productService) {
        this.productService = productService;
    }

    @Override
    public ResponseEntity<List<ProductoResponse>> getAllProductos() {
        try {
            List<ProductoResponse> products = productService.getProducts();

            if (products.isEmpty()) {
                return ResponseEntity.noContent().build();
            }

            return  ResponseEntity.ok(products);
        } catch (Exception e) {
            //log.error("Error get all products.", e);
            return ResponseEntity.internalServerError().build();
        }
    }

    @Override
    public ResponseEntity<ProductoResponse> getProductoById(Integer id) {
        try {
            Optional<ProductoResponse> product = productService.getProduct(id);

            if (product.isEmpty()) {
                return ResponseEntity.noContent().build();
            }

            return ResponseEntity.ok(product.get());
        } catch (Exception e) {
            //log.error("Error get product.", e);
            return ResponseEntity.internalServerError().build();
        }
    }
}
