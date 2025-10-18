package com.example.tallerescenariotiendaonline.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "clientes")
@Data
@NoArgsConstructor
@EqualsAndHashCode(exclude = {"direccion", "pedidos"})
@ToString(exclude = {"direccion", "pedidos"})

public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false, unique = true)
    private String email;

    // 1:1 - Lado Inverso. Mapeado por la FK en Direccion.
    @OneToOne(mappedBy = "cliente", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private Direccion direccion;

    // 1:N - Lado Dueño. Se eliminan los Pedidos si se elimina el Cliente (orphanRemoval).
    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Pedido> pedidos = new ArrayList<>();

    // Método utilitario para configurar la bidireccionalidad 1:1
    public void setDireccion(Direccion d) {
        if (d == null) {
            if (this.direccion != null) {
                this.direccion.setCliente(null);
            }
        } else {
            d.setCliente(this);
        }
        this.direccion = d;
    }
}
