package com.example.tallerescenariotiendaonline.service;

import com.example.tallerescenariotiendaonline.dto.ClienteRequest;
import com.example.tallerescenariotiendaonline.model.Cliente;
import com.example.tallerescenariotiendaonline.repository.ClienteRepository;
// Importaciones necesarias para Direccion y Optional
import com.example.tallerescenariotiendaonline.model.Direccion;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository clienteRepository;
    // ... otros repositorios/servicios (e.g., DireccionRepository)

    // El método POST ya debería existir, pero lo incluyo como referencia
    @Transactional
    public Cliente crearCliente(ClienteRequest request) {
        Cliente cliente = new Cliente();
        cliente.setNombre(request.getNombre());
        cliente.setEmail(request.getEmail());

        // Crear y asignar la dirección
        Direccion direccion = new Direccion();
        direccion.setCalle(request.getDireccion().getCalle());
        direccion.setCiudad(request.getDireccion().getCiudad());
        direccion.setPais(request.getDireccion().getPais());
        direccion.setZip(request.getDireccion().getZip());

        cliente.setDireccion(direccion);
        direccion.setCliente(cliente); // Bidireccionalidad

        return clienteRepository.save(cliente);
    }

    // ==========================================================
    // MÉTODOS AÑADIDOS PARA EL CRUD COMPLETO (SOLUCIÓN AL ERROR)
    // ==========================================================

    // 2. Método para listar todos los clientes (usado por el GET /clientes)
    // Asume que ClienteRepository tiene un método para cargar la dirección eficientemente
    public List<Cliente> listarClientesConDireccion() {
        // Usa el método que definiste para carga ansiosa (probablemente findAllWithDireccion o similar)
        // Si no tienes ese método, usa el simple:
        return clienteRepository.findAll();
    }

    // 3. Método para obtener un cliente por ID (usado por el GET /clientes/{id})
    public Optional<Cliente> obtenerCliente(Long id) {
        return clienteRepository.findById(id);
    }

    // 4. Método para actualizar el cliente (usado por el PUT /clientes/{id})
    @Transactional
    public Cliente actualizarCliente(Long id, ClienteRequest request) {
        Cliente clienteExistente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con ID: " + id));

        // Actualiza datos del cliente
        clienteExistente.setNombre(request.getNombre());
        clienteExistente.setEmail(request.getEmail());

        // Actualiza datos de la dirección anidada
        if (request.getDireccion() != null) {
            Direccion direccion = clienteExistente.getDireccion();
            if (direccion == null) {
                // Si no existía dirección, créala
                direccion = new Direccion();
                clienteExistente.setDireccion(direccion);
                direccion.setCliente(clienteExistente);
            }
            direccion.setCalle(request.getDireccion().getCalle());
            direccion.setCiudad(request.getDireccion().getCiudad());
            direccion.setPais(request.getDireccion().getPais());
            direccion.setZip(request.getDireccion().getZip());
            // No es necesario guardar la dirección por separado si está marcada como Cascade.ALL
        }

        return clienteRepository.save(clienteExistente);
    }

    // 5. Método para eliminar el cliente (usado por el DELETE /clientes/{id})
    @Transactional
    public void eliminarCliente(Long id) {
        if (!clienteRepository.existsById(id)) {
            throw new RuntimeException("Cliente no encontrado con ID: " + id);
        }
        clienteRepository.deleteById(id);
    }
}