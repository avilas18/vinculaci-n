package com.ug.ec.dao;

import com.ug.ec.domain.NacionalidadEtnica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NacionalidadEtnicaDao extends JpaRepository<NacionalidadEtnica, Long> {
}
