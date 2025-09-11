package marda.apps.api_orders_management.business.domain.mappers;

import marda.apps.api_orders_management.business.data.model.entities.ClientEntity;
import marda.apps.api_orders_management.model.ClienteRequest;
import marda.apps.api_orders_management.model.ClienteResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(
        componentModel = "spring"
)
public interface ClientMapper {
    // For create, to DB
    @Mapping(target = "fechaCreacion", expression = "java(java.time.LocalDateTime.now())")
    ClientEntity toEntity(ClienteRequest request);

    // For gets
    ClienteResponse toResponse(ClientEntity entity);

    void updateEntityFromRequest(ClienteRequest request, @MappingTarget ClientEntity entity);
}
