package com.ug.ec.dao;

import com.ug.ec.domain.Permiso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PermisoDao extends JpaRepository<Permiso, Long> {
}
