package com.example.tallerescenariotiendaonline.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "direcciones")
@Data
@NoArgsConstructor

public class Direccion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String calle;
    private String ciudad;
    private String pais;
    private String zip;

    // Relación One-to-One: Lado Dueño (contiene la FK)
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id", unique = true, nullable = false)
    private Cliente cliente;

    // Método setter para mantener la bidireccionalidad (llamado desde Cliente)
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
}
