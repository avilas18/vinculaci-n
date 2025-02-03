package com.ug.ec.dao;

import com.ug.ec.domain.RegistroCambio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RegistroCambioDao extends JpaRepository<RegistroCambio, Long> {
}
