package com.ug.ec.interfaces;

import com.ug.ec.dto.paciente.PacienteDto;
import com.ug.ec.dto.paciente.PacienteSaveDto;

import java.util.List;

public interface IPaciente {
	List<PacienteDto> getAll();
	PacienteDto getById(Long id);
	PacienteDto create(PacienteSaveDto pacienteSaveDto);
	PacienteDto update(PacienteSaveDto pacienteSaveDto);
	void delete(Long id);
}
