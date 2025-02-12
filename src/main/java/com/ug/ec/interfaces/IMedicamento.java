package com.ug.ec.interfaces;

import com.ug.ec.domain.Medicamento;
import com.ug.ec.dto.medicamento.MedicamentoCreateDto;
import com.ug.ec.dto.medicamento.MedicamentoDto;
import com.ug.ec.dto.medicamento.MedicamentoSearchDto;
import com.ug.ec.dto.medicamento.MedicamentoUpdateDto;

import java.util.List;

public interface IMedicamento {
    List<MedicamentoDto> getAll();
    MedicamentoSearchDto getById(Long id);
    MedicamentoDto create(MedicamentoCreateDto dto);
    MedicamentoDto update(MedicamentoUpdateDto dto);
    void fieldsUpdate(Medicamento destino, MedicamentoUpdateDto origen);
    void delete(Long id);
}
