package com.ug.ec.interfaces;

import java.util.List;

import com.ug.ec.domain.Paciente;
import com.ug.ec.dto.paciente.PacienteDto;
import com.ug.ec.dto.paciente.PacienteCreateDto;
import com.ug.ec.dto.paciente.PacienteSearchDto;
import com.ug.ec.dto.paciente.PacienteUpdateDto;

public interface IPaciente {
	List<PacienteDto> getAll();
	PacienteSearchDto getById(Long id);
	PacienteDto create(PacienteCreateDto dto);
	PacienteDto update(PacienteUpdateDto dto);
	void fieldsUpdate(Paciente destino, PacienteUpdateDto origen);
	void delete(Long id);
}
