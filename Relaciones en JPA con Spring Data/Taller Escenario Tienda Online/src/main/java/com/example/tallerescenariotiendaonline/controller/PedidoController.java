package com.example.tallerescenariotiendaonline.controller;

import com.example.tallerescenariotiendaonline.dto.ItemPedidoRequest;
import com.example.tallerescenariotiendaonline.dto.ItemPedidoResponse;
import com.example.tallerescenariotiendaonline.dto.PedidoResponse;
import com.example.tallerescenariotiendaonline.model.Pedido;
import com.example.tallerescenariotiendaonline.model.ItemPedido;
import com.example.tallerescenariotiendaonline.service.PedidoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/pedidos")
@RequiredArgsConstructor
public class PedidoController {
    private final PedidoService pedidoService;

    // 1. POST /pedidos/clientes/{clienteId} (crear pedido con items)
    @PostMapping("/clientes/{clienteId}")
    public ResponseEntity<PedidoResponse> crearPedido(
            @PathVariable Long clienteId,
            @RequestBody List<ItemPedidoRequest> itemsRequest) {

        Pedido pedido = pedidoService.crearPedido(clienteId, itemsRequest);
        return new ResponseEntity<>(mapToPedidoResponse(pedido), HttpStatus.CREATED);
    }

    // 2. GET /pedidos (listar todos)
    @GetMapping
    public ResponseEntity<List<PedidoResponse>> listarPedidos() {
        List<Pedido> pedidos = pedidoService.findAll(); // Asume que este método existe en PedidoService

        List<PedidoResponse> responses = pedidos.stream()
                .map(this::mapToPedidoResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(responses);
    }

    // 3. GET /pedidos/{id} (obtener por ID con DTO)
    @GetMapping("/{id}")
    public ResponseEntity<PedidoResponse> getPedido(@PathVariable Long id) {
        Pedido pedido = pedidoService.findPedidoConItems(id);
        return ResponseEntity.ok(mapToPedidoResponse(pedido));
    }

    // 4. PUT /pedidos/{id}/estado?valor=ENVIADO (actualizar estado)
    @PutMapping("/{id}/estado")
    public ResponseEntity<PedidoResponse> cambiarEstado(
            @PathVariable Long id,
            @RequestParam String valor) {

        Pedido pedido = pedidoService.cambiarEstado(id, valor.toUpperCase());
        return ResponseEntity.ok(mapToPedidoResponse(pedido));
    }

    // 5. DELETE /pedidos/{id} (eliminar/anular)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPedido(@PathVariable Long id) {
        pedidoService.eliminarPedido(id); // Asume que este método existe en PedidoService
        return ResponseEntity.noContent().build();
    }


    // =========================================================================
    // Mapeador (Funciones auxiliares, ya estaban en tu código)
    // =========================================================================

    private PedidoResponse mapToPedidoResponse(Pedido pedido) {
        // ... (Tu código existente)
        PedidoResponse response = new PedidoResponse();
        response.setId(pedido.getId());
        response.setFecha(pedido.getFecha());
        response.setEstado(pedido.getEstado());
        response.setTotal(pedido.getTotal());
        response.setClienteId(pedido.getCliente().getId());

        List<ItemPedidoResponse> itemResponses = pedido.getItems().stream()
                .map(this::mapToItemPedidoResponse)
                .collect(Collectors.toList());
        response.setItems(itemResponses);
        return response;
    }

    private ItemPedidoResponse mapToItemPedidoResponse(ItemPedido item) {
        // ... (Tu código existente)
        ItemPedidoResponse response = new ItemPedidoResponse();
        response.setProductoNombre(item.getProducto().getNombre());
        response.setCantidad(item.getCantidad());
        response.setPrecioUnitario(item.getPrecioUnitario());

        BigDecimal subtotal = item.getPrecioUnitario().multiply(BigDecimal.valueOf(item.getCantidad()));
        response.setSubtotal(subtotal);
        return response;
    }
}