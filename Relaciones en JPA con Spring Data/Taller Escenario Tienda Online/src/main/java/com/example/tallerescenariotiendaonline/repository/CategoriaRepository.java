package com.example.tallerescenariotiendaonline.repository;

import com.example.tallerescenariotiendaonline.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional; // Necesario para envolver el resultado

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
    Optional<Categoria> findByNombre(String nombre);
}
