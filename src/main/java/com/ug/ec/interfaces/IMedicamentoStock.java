package com.ug.ec.interfaces;

import com.ug.ec.dto.MedicamentoStockDto;

import java.util.List;

public interface IMedicamentoStock {
    List<MedicamentoStockDto> getAll();
    MedicamentoStockDto getById(Long id);
    MedicamentoStockDto create(MedicamentoStockDto medicamentoStockDto);
    MedicamentoStockDto update(Long id, MedicamentoStockDto medicamentoStockDto);
    void delete(Long id);
}
