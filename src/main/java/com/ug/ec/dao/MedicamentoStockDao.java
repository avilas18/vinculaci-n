package com.ug.ec.dao;
import com.ug.ec.domain.MedicamentoStock;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MedicamentoStockDao extends JpaRepository<MedicamentoStock, Long> {
}
