package com.ug.ec.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PersonaDao extends JpaRepository<Persona, Long> {
    Optional<Persona> findByCedula(String cedula);
}
