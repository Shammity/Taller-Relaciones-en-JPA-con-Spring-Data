package com.example.tallerescenariotiendaonline.controller;

import com.example.tallerescenariotiendaonline.dto.ClienteRequest;
import com.example.tallerescenariotiendaonline.dto.ClienteResponse;
import com.example.tallerescenariotiendaonline.dto.DireccionResponse;
import com.example.tallerescenariotiendaonline.model.Cliente;
import com.example.tallerescenariotiendaonline.service.ClienteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/clientes")
@RequiredArgsConstructor
public class ClienteController {
    private final ClienteService clienteService;

    // 1. POST /clientes (crear cliente con dirección)
    @PostMapping
    public ResponseEntity<ClienteResponse> crearCliente(@RequestBody ClienteRequest request) {
        Cliente cliente = clienteService.crearCliente(request);
        return new ResponseEntity<>(mapToClienteResponse(cliente), HttpStatus.CREATED);
    }

    // 2. GET /clientes (listar clientes con dirección via EntityGraph)
    @GetMapping
    public ResponseEntity<List<ClienteResponse>> listarClientesConDireccion() {
        // Asume que el servicio usa el ClienteRepository.findAllWithDireccion()
        List<Cliente> clientes = clienteService.listarClientesConDireccion();

        List<ClienteResponse> responses = clientes.stream()
                .map(this::mapToClienteResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(responses);
    }

    // 3. GET /clientes/{id} (obtener por ID)
    @GetMapping("/{id}")
    public ResponseEntity<ClienteResponse> obtenerCliente(@PathVariable Long id) {
        return clienteService.obtenerCliente(id) // Asume que este método existe en ClienteService
                .map(this::mapToClienteResponse)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 4. PUT /clientes/{id} (actualizar cliente y dirección)
    @PutMapping("/{id}")
    public ResponseEntity<ClienteResponse> actualizarCliente(@PathVariable Long id, @RequestBody ClienteRequest request) {
        Cliente cliente = clienteService.actualizarCliente(id, request); // Asume que este método maneja la actualización
        return ResponseEntity.ok(mapToClienteResponse(cliente));
    }

    // 5. DELETE /clientes/{id} (eliminar)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCliente(@PathVariable Long id) {
        clienteService.eliminarCliente(id); // Asume que este método existe en ClienteService
        return ResponseEntity.noContent().build();
    }


    // =========================================================================
    // Mapeador (Función auxiliar)
    // =========================================================================

    private ClienteResponse mapToClienteResponse(Cliente cliente) {
        ClienteResponse response = new ClienteResponse();
        response.setId(cliente.getId());
        response.setNombre(cliente.getNombre());
        response.setEmail(cliente.getEmail());

        if (cliente.getDireccion() != null) {
            DireccionResponse dResponse = new DireccionResponse();
            dResponse.setCalle(cliente.getDireccion().getCalle());
            dResponse.setCiudad(cliente.getDireccion().getCiudad());
            dResponse.setPais(cliente.getDireccion().getPais());
            dResponse.setZip(cliente.getDireccion().getZip());
            response.setDireccion(dResponse);
        }

        return response;
    }
}