package marda.apps.api_orders_management.business.data.model.entities;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "PRODUCTOS")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class ProductEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String descripcion;
    private BigDecimal precioUnitario;
    private BigDecimal stock;
    private String estado;
    @Column(name = "FECHA_CREACION")
    private LocalDateTime fechaCreacion;
}
