package com.ug.ec.dao;

import com.ug.ec.domain.Persona;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PersonaDao extends JpaRepository<Persona, Long> {
    Optional<Persona> findByCedula(String cedula);
    boolean existsByCedulaAndIdNot(String cedula, Long id);
    boolean existsByTelefonoAndIdNot(String telefono, Long id);

    boolean existsByCedula(String cedula);
    boolean existsByTelefono(String telefono);
}
