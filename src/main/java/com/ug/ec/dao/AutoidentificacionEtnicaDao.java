package com.ug.ec.dao;

import com.ug.ec.domain.AutoidentificacionEtnica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AutoidentificacionEtnicaDao extends JpaRepository<AutoidentificacionEtnica, Long> {
}
