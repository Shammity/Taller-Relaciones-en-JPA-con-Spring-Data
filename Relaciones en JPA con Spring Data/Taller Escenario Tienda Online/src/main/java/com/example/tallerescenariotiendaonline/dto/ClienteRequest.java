package com.example.tallerescenariotiendaonline.dto;

import lombok.Data;
@Data

public class ClienteRequest {
    private String nombre;
    private String email;
    // Anidamos el DTO de dirección para crear ambos en una sola operación
    private DireccionRequest direccion;
}
