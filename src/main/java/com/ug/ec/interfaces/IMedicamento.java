package com.ug.ec.interfaces;

import com.ug.ec.dto.MedicamentoDto;

import java.util.List;

public interface IMedicamento {
    List<MedicamentoDto> getAll();
    MedicamentoDto getById(Long id);
    MedicamentoDto create(MedicamentoDto medicamentoDto);
    MedicamentoDto update(Long id, MedicamentoDto medicamentoDto);
    void delete(Long id);
}
