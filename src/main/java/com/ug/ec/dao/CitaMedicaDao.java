package com.ug.ec.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CitaMedicaDao extends JpaRepository<CitaMedica, Long> {
}
