package com.ug.ec.interfaces;

import com.ug.ec.domain.ExpedienteDiagnostico;
import com.ug.ec.dto.expediente_diagnostico.ExpedienteDiagnosticoDto;
import com.ug.ec.dto.expediente_diagnostico.ExpedienteDiagnosticoSearchDto;
import com.ug.ec.dto.expediente_diagnostico.ExpedienteDiagnosticoUpdateDto;
import com.ug.ec.dto.expediente_diagnostico.ExpedienteDiagnosticoCreateDto;

import java.util.List;

public interface IExpedienteDiagnostico {
    List<ExpedienteDiagnosticoDto> getAll();
    ExpedienteDiagnosticoSearchDto getById(Long id);
    ExpedienteDiagnosticoDto create(ExpedienteDiagnosticoCreateDto dto);
    ExpedienteDiagnosticoDto update(ExpedienteDiagnosticoUpdateDto dto);
    void fieldsUpdate(ExpedienteDiagnostico destino, ExpedienteDiagnosticoUpdateDto origen);
    void delete(Long id);
}
