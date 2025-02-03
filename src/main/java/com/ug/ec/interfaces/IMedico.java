package com.ug.ec.interfaces;

import com.ug.ec.dto.medico.MedicoDto;
import com.ug.ec.dto.medico.MedicoSaveDto;

import java.util.List;

public interface IMedico {
    List<MedicoDto> getAll();
    MedicoDto getById(Long id);
    MedicoDto create(MedicoSaveDto medicoSaveDto);
    MedicoDto update(MedicoSaveDto medicoSaveDto);
    void delete(Long id);
}
