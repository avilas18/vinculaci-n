package com.ug.ec.interfaces;

import com.ug.ec.domain.Medico;
import com.ug.ec.dto.medico.MedicoCreateDto;
import com.ug.ec.dto.medico.MedicoDto;
import com.ug.ec.dto.medico.MedicoSearchDto;
import com.ug.ec.dto.medico.MedicoUpdateDto;

import java.util.List;

public interface IMedico {
    List<MedicoDto> getAll();
    MedicoSearchDto getById(Long id);
    MedicoDto create(MedicoCreateDto dto);
    MedicoDto update(MedicoUpdateDto dto);
    void fieldsUpdate(Medico destino, MedicoUpdateDto origen);
    void delete(Long id);
}
