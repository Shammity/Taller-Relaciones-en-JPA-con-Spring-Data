package com.example.tallerescenariotiendaonline.dto;

import lombok.Data;

@Data

public class ClienteResponse {
    private Long id;
    private String nombre;
    private String email;
    private DireccionResponse direccion;
}
