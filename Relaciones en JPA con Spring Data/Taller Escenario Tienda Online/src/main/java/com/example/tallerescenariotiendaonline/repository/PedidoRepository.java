package com.example.tallerescenariotiendaonline.repository;

import com.example.tallerescenariotiendaonline.model.Pedido;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
    // Requisito: listar con items vía @EntityGraph
    // Esto asegura que ItemPedido y Producto se carguen en una sola consulta (JOIN)
    @EntityGraph(attributePaths = {"items", "items.producto"})
    Optional<Pedido> findById(Long id);

    // Requisito: total por cliente con SUM (Devuelve un objeto simple o DTO si lo creas)
    // Usamos Long como ejemplo de retorno
    @Query("SELECT SUM(p.total) FROM Pedido p WHERE p.cliente.id = :clienteId")
    BigDecimal sumTotalByClienteId(Long clienteId);
}