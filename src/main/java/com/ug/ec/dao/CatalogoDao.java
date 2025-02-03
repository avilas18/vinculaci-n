package com.ug.ec.dao;

import com.ug.ec.domain.Catalogo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CatalogoDao extends JpaRepository<Catalogo, Long> {
}
