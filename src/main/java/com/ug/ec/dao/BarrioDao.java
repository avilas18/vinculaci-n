package com.ug.ec.dao;

import com.ug.ec.domain.Barrio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BarrioDao extends JpaRepository<Barrio, Long> {
}
