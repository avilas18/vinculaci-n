package com.ug.ec.dao;

import com.ug.ec.domain.AgendamientoCita;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AgendamientoCitaDao extends JpaRepository<AgendamientoCita, Long> {
}
