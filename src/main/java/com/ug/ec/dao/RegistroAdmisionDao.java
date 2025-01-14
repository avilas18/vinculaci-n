package com.ug.ec.dao;

import com.ug.ec.domain.RegistroAdmision;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RegistroAdmisionDao extends JpaRepository<RegistroAdmision, Long> {
}
