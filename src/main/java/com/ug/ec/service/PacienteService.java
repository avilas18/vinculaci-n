package com.ug.ec.service;

import java.util.List;
import java.util.Optional;

import com.ug.ec.dao.BarrioDao;
import com.ug.ec.dao.NacionalidadEtnicaDao;
import com.ug.ec.dao.PacienteDao;
import com.ug.ec.dao.PersonaDao;
import com.ug.ec.domain.Barrio;
import com.ug.ec.domain.NacionalidadEtnica;
import com.ug.ec.domain.Paciente;
import com.ug.ec.domain.Persona;
import com.ug.ec.dto.paciente.PacienteDto;
import com.ug.ec.dto.paciente.PacienteCreateDto;
import com.ug.ec.dto.paciente.PacienteSearchDto;
import com.ug.ec.dto.paciente.PacienteUpdateDto;
import com.ug.ec.exception.CustomRuntimeException;
import com.ug.ec.interfaces.IPaciente;
import com.ug.ec.mapper.PacienteMapper;
import com.ug.ec.config.ApiUrlsConfig;  // Importar la clase de configuración
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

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
	private RestTemplate restTemplate;  // Inyección de RestTemplate

	@Override
	public List<PacienteDto> getAll() {
		try {
			List<Paciente> pacientes = pacienteDao.findAll();

			return pacienteMapper.toDtos(pacientes);

		} catch (RuntimeException e) {
			throw new CustomRuntimeException(
					e.getMessage(),
					HttpStatus.INTERNAL_SERVER_ERROR,
					"500"
			);
		}
	}

	@Override
	public PacienteSearchDto getById(Long id) {
		Paciente paciente = pacienteDao.findById(id)
				.orElseThrow(() -> new CustomRuntimeException(
						"Registro no encontrado",
						HttpStatus.NOT_FOUND,
						"404"
				));

		return pacienteMapper.toSearchDto(paciente);
	}

	@Override
	@Transactional
	public PacienteDto create(PacienteCreateDto dto) {
		// BUSCAMOS LAS RELACIONES
		Persona persona = personaDao.findById(dto.getPersona())
				.orElseThrow(() -> new CustomRuntimeException(
						"El paciente ingresado no existe",
						HttpStatus.NOT_FOUND,
						"404"
				));

		Barrio barrio = barrioDao.findById(dto.getBarrio())
				.orElseThrow(() -> new CustomRuntimeException(
						"El barrio ingresado no existe",
						HttpStatus.NOT_FOUND,
						"404"
				));

		NacionalidadEtnica nacionalidadEtnica = nacionalidadEtnicaDao.findById(dto.getNacionalidadEtnica())
				.orElseThrow(() -> new CustomRuntimeException(
						"La nacionalidad etnica ingresada no existe",
						HttpStatus.NOT_FOUND,
						"404"
				));

		// MAPEAMOS PACIENTE SAVE DTO A ENTIDAD PACIENTE
		Paciente paciente = pacienteMapper.toEntity(dto);

		// SETEAMOS LAS RELACIONES PERSONA - BARRIO - NACIONALIDA ETNICA
		paciente.setPersona(persona);
		paciente.setBarrio(barrio);
		paciente.setNacionalidadEtnica(nacionalidadEtnica);

		// GUARDAMOS EL NUEVO PACIENTE
		Paciente newPaciente = pacienteDao.save(paciente);

		// RETORNAMOS EL PACIENTE MAPEADO
		return pacienteMapper.toDto(newPaciente);
	}

	@Override
	@Transactional
	public PacienteDto update(PacienteUpdateDto dto) {
		Paciente pacienteSearch = pacienteDao.findById(dto.getId())
				.orElseThrow(() -> new CustomRuntimeException(
						"Registro no encontrado",
						HttpStatus.NOT_FOUND,
						"404"
				));

		Paciente beforeUpdate = new Paciente();
		BeanUtils.copyProperties(pacienteSearch, beforeUpdate);

		fieldsUpdate(pacienteSearch, dto);

		if (!pacienteSearch.equals(beforeUpdate)) {
			// ACTUALIZAMOS DATOS
			Paciente pacienteUpdate = pacienteDao.save(pacienteSearch);
			return pacienteMapper.toDto(pacienteUpdate);
		}

		return pacienteMapper.toDto(pacienteSearch);
	}

	@Override
	public void fieldsUpdate(Paciente destino, PacienteUpdateDto origen) {
		Optional.ofNullable(origen.getPersona()).ifPresent(id -> {
			destino.setPersona(
					personaDao.findById(id).orElseThrow(() -> new CustomRuntimeException(
							"La persona ingresada no existe",
							HttpStatus.NOT_FOUND,
							"404"
					))
			);
		});

		Optional.ofNullable(origen.getBarrio()).ifPresent(id -> {
			destino.setBarrio(
					barrioDao.findById(id).orElseThrow(() -> new CustomRuntimeException(
							"El barrio ingresado no existe",
							HttpStatus.NOT_FOUND,
							"404"
					))
			);
		});

		Optional.ofNullable(origen.getNacionalidadEtnica()).ifPresent(id -> {
			destino.setNacionalidadEtnica(
					nacionalidadEtnicaDao.findById(id).orElseThrow(() -> new CustomRuntimeException(
							"La nacionalidad etnica ingresada no existe",
							HttpStatus.NOT_FOUND,
							"404"
					))
			);
		});

		Optional.ofNullable(origen.getCallePrincipal()).ifPresent(destino::setCallePrincipal);
		Optional.ofNullable(origen.getCalleSecundaria()).ifPresent(destino::setCalleSecundaria);
		Optional.of(origen.getCondicionEdad()).ifPresent(destino::setCondicionEdad);
		Optional.ofNullable(origen.getFechaNacimiento()).ifPresent(destino::setFechaNacimiento);
		Optional.ofNullable(origen.getReferenciaLugar()).ifPresent(destino::setReferenciaLugar);
		Optional.ofNullable(origen.getLugarNacimiento()).ifPresent(destino::setLugarNacimiento);
	}

	@Override
	public void delete(Long id) {
		Paciente paciente = pacienteDao.findById(id)
				.orElseThrow(() -> new CustomRuntimeException(
						"Registro no encontrado",
						HttpStatus.NOT_FOUND,
						"404"
				));

		pacienteDao.delete(paciente);
	}

	// Nuevo método para obtener los pacientes desde una API externa
	public List<PacienteDto> getPacientesFromApi() {
		try {
			String url = ApiUrlsConfig.API_PACIENTES_URL;  // Acceder a la URL desde la configuración
			return restTemplate.getForObject(url, List.class);
		} catch (Exception e) {
			throw new CustomRuntimeException(
					"Error al obtener los pacientes desde la API externa",
					HttpStatus.INTERNAL_SERVER_ERROR,
					"500"
			);
		}
	}
}
