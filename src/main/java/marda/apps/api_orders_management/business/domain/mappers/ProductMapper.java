package marda.apps.api_orders_management.business.domain.mappers;

import marda.apps.api_orders_management.business.data.model.entities.ProductEntity;
import marda.apps.api_orders_management.model.ProductoResponse;
import org.mapstruct.Mapper;

@Mapper(
        componentModel = "spring"
)
public interface ProductMapper {
    ProductoResponse toResponse(ProductEntity entity);
}
