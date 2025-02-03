package com.ug.ec.dao;

import com.ug.ec.domain.Provincia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProvinciaDao extends JpaRepository<Provincia, Long> {
}
