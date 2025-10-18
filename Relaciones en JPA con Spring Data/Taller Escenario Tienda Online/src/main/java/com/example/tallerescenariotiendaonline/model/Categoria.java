package com.example.tallerescenariotiendaonline.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "categorias")
@Data
@NoArgsConstructor
@EqualsAndHashCode(exclude = "productos")
@ToString(exclude = "productos")

public class Categoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nombre;

    // Relación Many-to-Many: Lado Inverso (mappedBy)
    // El 'fetch' por defecto en ManyToMany es LAZY.
    @ManyToMany(mappedBy = "categorias")
    private Set<Producto> productos = new HashSet<>();
}

