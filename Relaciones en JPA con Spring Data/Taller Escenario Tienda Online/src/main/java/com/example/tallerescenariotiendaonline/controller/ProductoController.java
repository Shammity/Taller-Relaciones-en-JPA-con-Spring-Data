package com.example.tallerescenariotiendaonline.controller;

import com.example.tallerescenariotiendaonline.model.Producto;
import com.example.tallerescenariotiendaonline.repository.ProductoRepository;
import com.example.tallerescenariotiendaonline.service.ProductoService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/productos")
@RequiredArgsConstructor
public class ProductoController {
    private final ProductoRepository productoRepository;
    private final ProductoService productoService;

    // 1. POST /productos (crear producto)
    @PostMapping
    public ResponseEntity<Producto> crearProducto(@RequestBody Producto producto) {
        return new ResponseEntity<>(productoRepository.save(producto), HttpStatus.CREATED);
    }

    // 2. GET /productos (listar y filtrar)
    @GetMapping
    public ResponseEntity<List<Producto>> listarProductos(
            @RequestParam(required = false) String categoria,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);

        if (categoria != null && !categoria.isEmpty()) {
            List<Producto> productos = productoRepository.findByCategoriasNombre(categoria, pageable);
            return ResponseEntity.ok(productos);
        }
        return ResponseEntity.ok(productoRepository.findAll(pageable).getContent());
    }

    // 3. GET /productos/{id} (obtener por ID)
    @GetMapping("/{id}")
    public ResponseEntity<Producto> obtenerPorId(@PathVariable Long id) {
        return productoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 4. PUT /productos/{id} (actualizar)
    @PutMapping("/{id}")
    public ResponseEntity<Producto> actualizarProducto(@PathVariable Long id, @RequestBody Producto productoDetails) {
        return productoRepository.findById(id)
                .map(producto -> {
                    // Actualiza solo los campos relevantes
                    producto.setNombre(productoDetails.getNombre());
                    producto.setPrecio(productoDetails.getPrecio());
                    producto.setStock(productoDetails.getStock());
                    // Nota: Las categorías se actualizan con el endpoint POST /productos/{id}/categorias
                    return ResponseEntity.ok(productoRepository.save(producto));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // 5. DELETE /productos/{id} (eliminar)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarProducto(@PathVariable Long id) {
        if (!productoRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        productoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // -- Endpoint de Asignación (Adicional) --
    // POST /productos/{id}/categorias (asignar categorías existentes o crear nuevas)
    @PostMapping("/{productoId}/categorias")
    public ResponseEntity<Producto> asignarCategorias(
            @PathVariable Long productoId,
            @RequestBody List<String> nombresCategorias) {
        Producto productoActualizado = productoService.asignarCategorias(productoId, nombresCategorias);
        return ResponseEntity.ok(productoActualizado);
    }
}
