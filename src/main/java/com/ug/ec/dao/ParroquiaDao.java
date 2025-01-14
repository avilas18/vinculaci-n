package com.ug.ec.dao;

import com.ug.ec.domain.Parroquia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ParroquiaDao extends JpaRepository<Parroquia, Long> {
}
