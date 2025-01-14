package com.ug.ec.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ExpedienteDiagnosticoDao extends JpaRepository<ExpedienteDiagnostico, Long> {
}
