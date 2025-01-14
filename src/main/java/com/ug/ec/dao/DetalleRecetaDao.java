package com.ug.ec.dao;

import com.ug.ec.domain.DetalleReceta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DetalleRecetaDao extends JpaRepository<DetalleReceta, Long> {
}
