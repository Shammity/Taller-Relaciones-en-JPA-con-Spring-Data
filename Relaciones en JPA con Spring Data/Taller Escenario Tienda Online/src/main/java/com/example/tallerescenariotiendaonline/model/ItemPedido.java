package com.example.tallerescenariotiendaonline.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Entity
// UniqueConstraint para evitar agregar el mismo producto dos veces al mismo pedido
@Table(name = "items_pedido", uniqueConstraints = {
        @UniqueConstraint(name = "uk_pedido_producto", columnNames = {"pedido_id", "producto_id"})
})
@Data
@NoArgsConstructor

public class ItemPedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // N:1 a Pedido (Lado dueño de la FK)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pedido_id", nullable = false)
    private Pedido pedido;

    // N:1 a Producto (Lado dueño de la FK)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "producto_id", nullable = false)
    private Producto producto;

    @Column(nullable = false)
    private Integer cantidad;

    @Column(nullable = false)
    private BigDecimal precioUnitario;
}

