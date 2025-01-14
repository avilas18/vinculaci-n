package com.ug.ec.dao;

import com.ug.ec.domain.Canton;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CantonDao extends JpaRepository<Canton, Long> {
}
