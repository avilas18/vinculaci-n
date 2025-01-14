package com.ug.ec.dao;

import com.ug.ec.domain.ExpedienteDiagnostico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ExpedienteDiagnosticoDao extends JpaRepository<ExpedienteDiagnostico, Long> {
}
