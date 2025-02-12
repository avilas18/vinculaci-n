package com.ug.ec.service;

import com.ug.ec.dao.PersonaDao;
import com.ug.ec.domain.Persona;
import com.ug.ec.dto.persona.PersonaDto;
import com.ug.ec.dto.persona.PersonaSearchDto;
import com.ug.ec.exception.CustomException;
import com.ug.ec.exception.CustomRuntimeException;
import com.ug.ec.interfaces.IPersona;
import com.ug.ec.mapper.PersonaMapper;
import com.ug.ec.config.ApiUrlsConfig;  // Inyecta la clase de configuración
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;

@Service
public class PersonaService implements IPersona {

    @Autowired
    private PersonaDao personaDao;

    @Autowired
    private PersonaMapper personaMapper;

    @Autowired
    private RestTemplate restTemplate;  // Asegúrate de tener RestTemplate configurado

    @Override
    public List<PersonaDto> getAll() {
        try {
            List<Persona> personas = personaDao.findAll();
            return personaMapper.toDtos(personas);
        } catch (RuntimeException e) {
            throw new CustomRuntimeException(
                    e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "500"
            );
        }
    }

    @Override
    public PersonaSearchDto getById(Long id) {
        Persona persona = personaDao.findById(id)
                .orElseThrow(() -> new CustomRuntimeException(
                        "Registro no encontrado",
                        HttpStatus.NOT_FOUND,
                        "404"
                ));

        return personaMapper.toSearchDto(persona);
    }

    @Override
    public PersonaDto create(PersonaDto dto) throws CustomException {
        boolean existsCedula = personaDao.existsByCedula(dto.getCedula());
        boolean existsTelefono = personaDao.existsByTelefono(dto.getTelefono());

        if(existsCedula) {
            throw new CustomException(
                    "La cedula ya esta registrada en otro usuario",
                    HttpStatus.BAD_REQUEST,
                    "400"
            );
        }

        if(existsTelefono) {
            throw new CustomException(
                    "El telefono ya esta registrado en otro usuario",
                    HttpStatus.BAD_REQUEST,
                    "400"
            );
        }

        Persona persona = personaMapper.toEntity(dto);
        Persona newPersona = personaDao.save(persona);

        return personaMapper.toDto(newPersona);
    }

    @Override
    public PersonaDto update(PersonaDto dto) throws CustomException {
        Persona personaSearch = personaDao.findById(dto.getId())
                .orElseThrow(() -> new CustomRuntimeException(
                        "Registro no encontrado",
                        HttpStatus.NOT_FOUND,
                        "404"
                ));

        Persona beforeUpdate = new Persona();
        BeanUtils.copyProperties(personaSearch, beforeUpdate);

        fieldsUpdate(personaSearch, dto);

        if(!personaSearch.equals(beforeUpdate)) {
            Persona personaUpdate = personaDao.save(personaSearch);
            return personaMapper.toDto(personaUpdate);
        }

        return personaMapper.toDto(personaSearch);
    }

    @Override
    public void fieldsUpdate(Persona destino, PersonaDto origen) throws CustomException {
        boolean existsCedula = personaDao.existsByCedulaAndIdNot(origen.getCedula(), origen.getId());
        boolean existsTelefono = personaDao.existsByTelefonoAndIdNot(origen.getTelefono(), origen.getId());

        if(existsCedula) {
            throw new CustomException(
                    "La cedula ya esta registrada en otro usuario",
                    HttpStatus.BAD_REQUEST,
                    "400"
            );
        }

        if(existsTelefono) {
            throw new CustomException(
                    "El telefono ya esta registrado en otro usuario",
                    HttpStatus.BAD_REQUEST,
                    "400"
            );
        }

        Optional.ofNullable(origen.getCedula()).ifPresent(destino::setCedula);
        Optional.ofNullable(origen.getDireccion()).ifPresent(destino::setDireccion);
        Optional.ofNullable(origen.getEstado()).ifPresent(destino::setEstado);
        Optional.ofNullable(origen.getPrimerApellido()).ifPresent(destino::setPrimerApellido);
        Optional.ofNullable(origen.getSegundoApellido()).ifPresent(destino::setSegundoApellido);
        Optional.ofNullable(origen.getPrimerNombre()).ifPresent(destino::setPrimerNombre);
        Optional.ofNullable(origen.getSegundoNombre()).ifPresent(destino::setSegundoNombre);
        Optional.ofNullable(origen.getCorreoElectronico()).ifPresent(destino::setCorreoElectronico);
        Optional.ofNullable(origen.getTelefono()).ifPresent(destino::setTelefono);
    }

    @Override
    public void delete(Long id) {
        Persona persona = personaDao.findById(id)
                .orElseThrow(() -> new CustomRuntimeException(
                        "Registro no encontrado",
                        HttpStatus.NOT_FOUND,
                        "404"
                ));

        personaDao.delete(persona);
    }

    // Nuevo método que obtiene los datos desde la API externa
    public List<PersonaDto> getPersonasFromApi() {
        try {
            String url = ApiUrlsConfig.API_PERSONAS_URL;  // Accedemos a la URL de provincias
            return restTemplate.getForObject(url, List.class);
        } catch (Exception e) {
            throw new CustomRuntimeException(
                    "Error al obtener las personas desde la API externa",
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "500"
            );
        }
    }
}
