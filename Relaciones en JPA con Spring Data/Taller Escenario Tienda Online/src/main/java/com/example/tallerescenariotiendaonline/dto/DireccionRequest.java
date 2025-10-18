package com.example.tallerescenariotiendaonline.dto;

import lombok.Data;

@Data

public class DireccionRequest {
    private String calle;
    private String ciudad;
    private String pais;
    private String zip;
}
