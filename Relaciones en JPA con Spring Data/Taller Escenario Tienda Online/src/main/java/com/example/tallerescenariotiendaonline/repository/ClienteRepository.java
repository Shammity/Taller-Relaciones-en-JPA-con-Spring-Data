package com.example.tallerescenariotiendaonline.repository;

import com.example.tallerescenariotiendaonline.model.Cliente;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query; // <-- ¡Importar esta!
import java.util.List;
import java.util.Optional;

public interface ClienteRepository extends JpaRepository<Cliente, Long>{
    // Requisito: Buscar por email
    Optional<Cliente> findByEmail(String email);

    // Requisito: Listar clientes con dirección vía @EntityGraph (EAGER Loading de la dirección)
    @Query("SELECT c FROM Cliente c") // <--- Añade la consulta JPQL genérica
    @EntityGraph(attributePaths = "direccion")
    List<Cliente> findAllWithDireccion();
}
