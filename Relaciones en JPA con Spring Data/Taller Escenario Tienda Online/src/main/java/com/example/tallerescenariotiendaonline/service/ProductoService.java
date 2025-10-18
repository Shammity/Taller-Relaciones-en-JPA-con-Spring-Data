package com.example.tallerescenariotiendaonline.service;

import com.example.tallerescenariotiendaonline.model.Categoria;
import com.example.tallerescenariotiendaonline.model.Producto;
import com.example.tallerescenariotiendaonline.repository.CategoriaRepository;
import com.example.tallerescenariotiendaonline.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor

public class ProductoService {
    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;

    @Transactional
    public Producto asignarCategorias(Long productoId, List<String> nombresCategorias) {
        Producto producto = productoRepository.findById(productoId)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        // 1. Convertir la lista de nombres a entidades Categoria (buscando o creando)
        Set<Categoria> categorias = nombresCategorias.stream()
                .map(nombre -> {
                    // Intenta buscar la categoría existente (por su nombre unique)
                    return categoriaRepository.findByNombre(nombre)
                            .orElseGet(() -> {
                                // Si no existe, crea una nueva.
                                Categoria nuevaCategoria = new Categoria();
                                nuevaCategoria.setNombre(nombre);
                                return categoriaRepository.save(nuevaCategoria);
                            });
                })
                .collect(Collectors.toSet());

        // 2. Asignar las categorías al producto
        producto.getCategorias().addAll(categorias);

        // 3. Guardar el producto (JPA actualizará la tabla producto_categoria)
        return productoRepository.save(producto);
    }
}
