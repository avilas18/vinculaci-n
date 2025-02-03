package com.ug.ec.service;

import com.ug.ec.dao.BarrioDao;
import com.ug.ec.dao.NacionalidadEtnicaDao;
import com.ug.ec.dao.PacienteDao;
import com.ug.ec.dao.PersonaDao;
import com.ug.ec.domain.Barrio;
import com.ug.ec.domain.NacionalidadEtnica;
import com.ug.ec.domain.Paciente;
import com.ug.ec.domain.Persona;
import com.ug.ec.dto.BarrioDto;
import com.ug.ec.dto.NacionalidadEtnicaDto;
import com.ug.ec.dto.PersonaDto;
import com.ug.ec.dto.paciente.PacienteDto;
import com.ug.ec.dto.paciente.PacienteSaveDto;
import com.ug.ec.interfaces.IPaciente;
import com.ug.ec.mapper.BarrioMapper;
import com.ug.ec.mapper.NacionalidadEtnicaMapper;
import com.ug.ec.mapper.PacienteMapper;
import com.ug.ec.mapper.PersonaMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PacienteService implements IPaciente {
	@Autowired
	private PacienteDao pacienteDao;
	@Autowired
	private PersonaDao personaDao;
	@Autowired
	private BarrioDao barrioDao;
	@Autowired
	private NacionalidadEtnicaDao nacionalidadEtnicaDao;

	@Autowired
	private PacienteMapper pacienteMapper;
	@Autowired
	private PersonaMapper personaMapper;
	@Autowired
	private BarrioMapper barrioMapper;
	@Autowired
	private NacionalidadEtnicaMapper nacionalidadEtnicaMapper;

	@Override
	public List<PacienteDto> getAll() {
		List<Paciente> pacientes = pacienteDao.findAll();

		if(pacientes.isEmpty()) return null;

		return pacienteMapper.toPacientesDtos(pacientes);
	}

	@Override
	public PacienteDto getById(Long id) {
		Paciente paciente = pacienteDao.findById(id)
				.orElse(null);

		if(paciente == null) return null;

		return pacienteMapper.toPacienteDto(paciente);
	}

	@Override
	@Transactional
	public PacienteDto create(PacienteSaveDto pacienteSaveDto) {
		// BUSCAMOS LAS RELACIONES
		Persona persona = personaDao.findById(
				pacienteSaveDto.getPersona().getId()
		).orElse(null);
		Barrio barrio = barrioDao.findById(
				pacienteSaveDto.getBarrio().getId()
		).orElse(null);
		NacionalidadEtnica nacionalidadEtnica = nacionalidadEtnicaDao.findById(
				pacienteSaveDto.getNacionalidadEtnica().getId()
		).orElse(null);

		// MAPEAMOS PACIENTE SAVE DTO A ENTIDAD PACIENTE
		Paciente paciente = pacienteMapper.toPaciente(pacienteSaveDto);

		// SETEAMOS LAS RELACIONES PERSONA - BARRIO - NACIONALIDA ETNICA
		paciente.setPersona(persona);
		paciente.setBarrio(barrio);
		paciente.setNacionalidadEtnica(nacionalidadEtnica);

		// GUARDAMOS EL NUEVO PACIENTE
		Paciente newPaciente = pacienteDao.save(paciente);

		// RETORNAMOS EL PACIENTE MAPEADO
		return pacienteMapper.toPacienteDto(newPaciente);
	}

	@Override
	@Transactional
	public PacienteDto update(PacienteSaveDto pacienteSaveDto) {
		boolean isPresent = pacienteDao.findById(pacienteSaveDto.getId()).isPresent();

		if(!isPresent) return null;

		Paciente paciente = pacienteMapper.toPaciente(pacienteSaveDto);

		// BUSCAMOS RELACIONES
		Persona persona = personaDao.findById(
				pacienteSaveDto.getPersona().getId()
		).orElse(null);
		Barrio barrio = barrioDao.findById(
				pacienteSaveDto.getBarrio().getId()
		).orElse(null);
		NacionalidadEtnica nacionalidadEtnica = nacionalidadEtnicaDao.findById(
				pacienteSaveDto.getNacionalidadEtnica().getId()
		).orElse(null);

		// ASIGNAMOS RELACIONES SI ESTÁN PRESENTES
		if (persona != null) {
			PersonaDto personaDto = pacienteSaveDto.getPersona();
			paciente.setPersona(personaMapper.toPersona(personaDto));
		}

		if (barrio != null) {
			BarrioDto barrioDto = pacienteSaveDto.getBarrio();
			paciente.setBarrio(barrioMapper.toBarrio(barrioDto));
		}

		if (nacionalidadEtnica != null) {
			NacionalidadEtnicaDto nacionalidadEtnicaDto = pacienteSaveDto.getNacionalidadEtnica();
			paciente.setNacionalidadEtnica(nacionalidadEtnicaMapper.toNacionalidadEtnica(nacionalidadEtnicaDto));
		}

		// ACTUALIZAMOS DATOS
		Paciente pacienteUpdate = pacienteDao.save(paciente);

		return pacienteMapper.toPacienteDto(pacienteUpdate);
	}

	@Override
	public void delete(Long id) {
		Paciente paciente = pacienteDao.findById(id).orElse(null);

		if(paciente == null) return;

		pacienteDao.delete(paciente);
	}
}

