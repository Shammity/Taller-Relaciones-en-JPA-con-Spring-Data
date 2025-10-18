package com.example.tallerescenariotiendaonline.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "pedidos")
@Data
@NoArgsConstructor
@EqualsAndHashCode(exclude = "items")
@ToString(exclude = "items")

public class Pedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime fecha = LocalDateTime.now(); // Valor por defecto

    @Column(nullable = false)
    private String estado; // NUEVO, PAGADO, ENVIADO, CANCELADO

    @Column(nullable = false)
    private BigDecimal total = BigDecimal.ZERO;

    // N:1 - Lado Dueño (contiene la FK del cliente)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    // 1:N - Lado Dueño (hacia la entidad intermedia ItemPedido)
    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ItemPedido> items = new ArrayList<>();

    // Métodos utilitarios para mantener la bidireccionalidad de ItemPedido
    public void addItem(ItemPedido item) {
        items.add(item);
        item.setPedido(this);
    }

    public void removeItem(ItemPedido item) {
        items.remove(item);
        item.setPedido(null); // Desvincula
    }
}
