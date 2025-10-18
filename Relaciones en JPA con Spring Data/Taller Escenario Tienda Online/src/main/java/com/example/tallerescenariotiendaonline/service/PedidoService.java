package com.example.tallerescenariotiendaonline.service;

import com.example.tallerescenariotiendaonline.dto.ItemPedidoRequest;
import com.example.tallerescenariotiendaonline.model.*;
import com.example.tallerescenariotiendaonline.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PedidoService {
    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final ProductoRepository productoRepository;

    // Excepción personalizada para Stock (debes crearla)
    private static class StockException extends RuntimeException {
        public StockException(String message) {
            super(message);
        }
    }

    // Excepción personalizada para Pedido no encontrado
    private static class PedidoNotFoundException extends RuntimeException {
        public PedidoNotFoundException(Long id) {
            super("Pedido con ID " + id + " no encontrado.");
        }
    }

    // =========================================================================
    // 1. POST /pedidos (Crear Pedido) - Método existente y correcto
    // =========================================================================

    @Transactional
    public Pedido crearPedido(Long clienteId, List<ItemPedidoRequest> itemsRequest) {
        Cliente cliente = clienteRepository.findById(clienteId)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado."));

        Pedido pedido = new Pedido();
        pedido.setCliente(cliente);
        pedido.setEstado("NUEVO");
        BigDecimal totalCalculado = BigDecimal.ZERO;

        for (ItemPedidoRequest itemReq : itemsRequest) {
            Producto producto = productoRepository.findById(itemReq.getProductoId())
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado: " + itemReq.getProductoId()));

            // Validar y Decrementar Stock
            if (producto.getStock() < itemReq.getCantidad()) {
                throw new StockException("Stock insuficiente para el producto: " + producto.getNombre());
            }
            producto.setStock(producto.getStock() - itemReq.getCantidad());
            productoRepository.save(producto);

            // Crear el ItemPedido
            ItemPedido itemPedido = new ItemPedido();
            itemPedido.setProducto(producto);
            itemPedido.setCantidad(itemReq.getCantidad());
            itemPedido.setPrecioUnitario(producto.getPrecio());

            // Calcular Total
            BigDecimal subtotal = producto.getPrecio().multiply(BigDecimal.valueOf(itemReq.getCantidad()));
            totalCalculado = totalCalculado.add(subtotal);

            pedido.addItem(itemPedido);
        }

        pedido.setTotal(totalCalculado);
        return pedidoRepository.save(pedido);
    }

    // =========================================================================
    // 2. GET /pedidos (Listar todos) - ¡MÉTODO AÑADIDO!
    // =========================================================================

    @Transactional(readOnly = true)
    public List<Pedido> findAll() {
        // En un caso real, podrías necesitar un método con EntityGraph para evitar N+1
        return pedidoRepository.findAll();
    }

    // =========================================================================
    // 3. GET /pedidos/{id} (Buscar por ID) - Método existente y renombrado
    // =========================================================================

    @Transactional(readOnly = true)
    public Pedido findPedidoConItems(Long id) {
        // Usamos el método con @EntityGraph definido en PedidoRepository
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new PedidoNotFoundException(id));
    }


    // =========================================================================
    // 4. PUT /pedidos/{id}/estado (Cambiar Estado) - Método existente y correcto
    // =========================================================================

    @Transactional
    public Pedido cambiarEstado(Long pedidoId, String nuevoEstado) {
        Pedido pedido = pedidoRepository.findById(pedidoId)
                .orElseThrow(() -> new PedidoNotFoundException(pedidoId));

        String estadoAnterior = pedido.getEstado();

        // REGLA DE NEGOCIO: Revertir stock si el pedido pasa a CANCELADO desde un estado
        // donde el stock ya fue descontado (NUEVO o PAGADO).
        if (("NUEVO".equals(estadoAnterior) || "PAGADO".equals(estadoAnterior))
                && "CANCELADO".equals(nuevoEstado)) {
            revertirStock(pedido);
        }

        pedido.setEstado(nuevoEstado);
        return pedidoRepository.save(pedido);
    }

    // =========================================================================
    // 5. DELETE /pedidos/{id} (Eliminar/Anular) - ¡MÉTODO AÑADIDO!
    // =========================================================================

    @Transactional
    public void eliminarPedido(Long id) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new PedidoNotFoundException(id));

        // REGLA DE NEGOCIO: Antes de eliminar (o anular), revertir el stock si no se ha hecho
        // Asumimos que solo se elimina un pedido que está en estado NUEVO o PAGADO
        if ("NUEVO".equals(pedido.getEstado()) || "PAGADO".equals(pedido.getEstado())) {
            revertirStock(pedido);
        }

        // Si tienes la relación en ItemPedido marcada como CascadeType.REMOVE,
        // simplemente eliminas el padre (Pedido)
        pedidoRepository.delete(pedido);
    }


    // =========================================================================
    // Métodos Auxiliares
    // =========================================================================

    private void revertirStock(Pedido pedido) {
        for (ItemPedido item : pedido.getItems()) {
            Producto producto = item.getProducto();
            producto.setStock(producto.getStock() + item.getCantidad());
            productoRepository.save(producto);
        }
    }
}
