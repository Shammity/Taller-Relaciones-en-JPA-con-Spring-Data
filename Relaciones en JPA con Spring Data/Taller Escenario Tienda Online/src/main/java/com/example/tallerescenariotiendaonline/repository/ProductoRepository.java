package com.example.tallerescenariotiendaonline.repository;

import com.example.tallerescenariotiendaonline.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
    // Requisito: findByCategoriasNombre (consulta derivada para N:M)
    // Se usa Pageable para el requisito de paginación
    List<Producto> findByCategoriasNombre(String nombre, Pageable pageable);
}
