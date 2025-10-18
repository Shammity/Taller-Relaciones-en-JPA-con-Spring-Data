package com.example.tallerescenariotiendaonline.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data

public class ItemPedidoResponse {
    private String productoNombre;
    private Integer cantidad;
    private BigDecimal precioUnitario;
    private BigDecimal subtotal;
}
