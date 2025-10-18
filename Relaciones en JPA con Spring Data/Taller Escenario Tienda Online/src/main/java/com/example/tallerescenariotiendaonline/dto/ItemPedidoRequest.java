package com.example.tallerescenariotiendaonline.dto;

import lombok.Data;

@Data

public class ItemPedidoRequest {
    private Long productoId; // Solo necesitamos el ID para buscar el Producto
    private Integer cantidad;
}
