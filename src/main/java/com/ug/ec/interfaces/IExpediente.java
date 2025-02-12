package com.ug.ec.interfaces;

import com.ug.ec.domain.Expediente;
import com.ug.ec.dto.expediente.ExpedienteCreateDto;
import com.ug.ec.dto.expediente.ExpedienteDto;
import com.ug.ec.dto.expediente.ExpedienteSearchDto;
import com.ug.ec.dto.expediente.ExpedienteUpdateDto;

import java.util.List;

public interface IExpediente {
    List<ExpedienteDto> getAll();
    ExpedienteSearchDto getById(Long id);
    ExpedienteDto create(ExpedienteCreateDto dto);
    ExpedienteDto update(ExpedienteUpdateDto dto);
    void fieldUpdate(Expediente destino, ExpedienteUpdateDto origen);
    void delete(Long id);

}
