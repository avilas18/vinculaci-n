package com.ug.ec.interfaces;

import com.ug.ec.dto.ExpedienteDiagnosticoDto;

import java.util.List;

public interface IExpedienteDiagnostico {
    List<ExpedienteDiagnosticoDto> getAll();
    ExpedienteDiagnosticoDto getById(Long id);
    ExpedienteDiagnosticoDto create(ExpedienteDiagnosticoDto expedienteDiagnosticoDto);
    ExpedienteDiagnosticoDto update(Long id, ExpedienteDiagnosticoDto expedienteDiagnosticoDto);
    void delete(Long id);
}
