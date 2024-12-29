package com.ug.ec.interfaces;

import com.ug.ec.dto.ExpedienteDto;

import java.util.List;

public interface IExpediente {
    List<ExpedienteDto> getAll();
    ExpedienteDto getById(Long id);
    ExpedienteDto create(ExpedienteDto expedienteDto);
    ExpedienteDto update(Long id, ExpedienteDto expedienteDto);
    void delete(Long id);

}
