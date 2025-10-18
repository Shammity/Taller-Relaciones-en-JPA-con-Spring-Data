package com.example.tallerescenariotiendaonline.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data

public class PedidoResponse {
    private Long id;
    private LocalDateTime fecha;
    private String estado;
    private BigDecimal total;
    private Long clienteId;

    // Lista de ítems del pedido (resuelve la relación N:M)
    private List<ItemPedidoResponse> items;
}
