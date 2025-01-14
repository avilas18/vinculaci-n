package com.ug.ec.dao;

import com.ug.ec.domain.Rol;
import com.ug.ec.utils.RolEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RolDao extends JpaRepository<Rol, Long> {
    Optional<Rol> findByName(RolEnum name);
}
