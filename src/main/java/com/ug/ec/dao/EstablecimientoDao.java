package com.ug.ec.dao;

import com.ug.ec.domain.Establecimiento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EstablecimientoDao extends JpaRepository<Establecimiento, Long> {
}
