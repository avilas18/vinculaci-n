package com.ug.ec.dao;

import com.ug.ec.domain.DetalleCatalogo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DetalleCatalogoDao extends JpaRepository<DetalleCatalogo, Long> {
}
