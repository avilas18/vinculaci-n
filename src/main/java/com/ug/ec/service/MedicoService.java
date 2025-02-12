package com.ug.ec.service;

import com.ug.ec.dao.MedicoDao;
import com.ug.ec.dao.PersonaDao;
import com.ug.ec.dao.UsuarioDao;
import com.ug.ec.domain.Medico;
import com.ug.ec.domain.Persona;
import com.ug.ec.domain.Usuario;
import com.ug.ec.dto.medico.MedicoCreateDto;
import com.ug.ec.dto.medico.MedicoSearchDto;
import com.ug.ec.dto.medico.MedicoUpdateDto;
import com.ug.ec.dto.medico.MedicoDto;
import com.ug.ec.exception.CustomRuntimeException;
import com.ug.ec.interfaces.IMedico;
import com.ug.ec.mapper.MedicoMapper;
import com.ug.ec.config.ApiUrlsConfig;  // Importar la clase de configuración
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

@Service
public class MedicoService implements IMedico {
    @Autowired
    private MedicoDao medicoDao;
    @Autowired
    private PersonaDao personaDao;
    @Autowired
    private UsuarioDao usuarioDao;

    @Autowired
    private MedicoMapper medicoMapper;

    @Autowired
    private RestTemplate restTemplate;  // Asegúrate de tener RestTemplate configurado

    @Override
    public List<MedicoDto> getAll() {
        try {
            List<Medico> medicos = medicoDao.findAll();
            return medicoMapper.toDtos(medicos);
        } catch (RuntimeException e) {
            throw new CustomRuntimeException(
                    e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "500"
            );
        }
    }

    @Override
    public MedicoSearchDto getById(Long id) {
        Medico medico = medicoDao.findById(id)
                .orElseThrow(() -> new CustomRuntimeException(
                        "Registro no encontrado",
                        HttpStatus.NOT_FOUND,
                        "404"
                ));

        return medicoMapper.toSearchDto(medico);
    }

    @Override
    @Transactional
    public MedicoDto create(MedicoCreateDto dto) {
        // BUSCAMOS LAS RELACIONES
        Persona persona = personaDao.findById(dto.getPersona())
                .orElseThrow(() -> new CustomRuntimeException(
                        "La persona ingresada no existe",
                        HttpStatus.NOT_FOUND,
                        "404"
                ));

        Usuario usuario = usuarioDao.findById(dto.getUsuario())
                .orElseThrow(() -> new CustomRuntimeException(
                        "El usuario ingresado no existe",
                        HttpStatus.NOT_FOUND,
                        "404"
                ));

        // MAPEAMOS MEDICO SAVE DTO A ENTIDAD MEDICO
        Medico medico = medicoMapper.toEntity(dto);

        // SETEAMOS LAS RELACIONES PERSONA - USUARIO
        medico.setPersona(persona);
        medico.setUsuario(usuario);

        // GUARDAMOS EL NUEVO MEDICO
        Medico newMedico = medicoDao.save(medico);

        // RETORNAMOS EL MEDICO MAPEADO
        return medicoMapper.toDto(newMedico);
    }

    @Override
    @Transactional
    public MedicoDto update(MedicoUpdateDto dto) {
        Medico medicoSearch = medicoDao.findById(dto.getId())
                .orElseThrow(() -> new CustomRuntimeException(
                        "Registro no encontrado",
                        HttpStatus.NOT_FOUND,
                        "404"
                ));

        Medico beforeUpdate = new Medico();
        BeanUtils.copyProperties(medicoSearch, beforeUpdate);

        fieldsUpdate(medicoSearch, dto);

        if (!medicoSearch.equals(beforeUpdate)) {
            Medico medicoUpdate = medicoDao.save(medicoSearch);
            return medicoMapper.toDto(medicoUpdate);
        }

        return medicoMapper.toDto(medicoSearch);
    }

    @Override
    public void fieldsUpdate(Medico destino, MedicoUpdateDto origen) {
        Optional.ofNullable(origen.getUsuario()).ifPresent(id -> {
            destino.setUsuario(
                    usuarioDao.findById(id).orElseThrow(() -> new CustomRuntimeException(
                            "El usuario ingresado no existe",
                            HttpStatus.NOT_FOUND,
                            "404"
                    ))
            );
        });

        Optional.ofNullable(origen.getPersona()).ifPresent(id -> {
            destino.setPersona(
                    personaDao.findById(id).orElseThrow(() -> new CustomRuntimeException(
                            "La persona ingresada no existe",
                            HttpStatus.NOT_FOUND,
                            "404"
                    ))
            );
        });

        Optional.ofNullable(origen.getFirma()).ifPresent(destino::setFirma);
        Optional.ofNullable(origen.getSello()).ifPresent(destino::setSello);
    }

    @Override
    public void delete(Long id) {
        Medico medico = medicoDao.findById(id)
                .orElseThrow(() -> new CustomRuntimeException(
                        "Registro no encontrado",
                        HttpStatus.NOT_FOUND,
                        "404"
                ));

        medicoDao.delete(medico);
    }

    // Nuevo método que obtiene los datos desde la API externa
    public List<MedicoDto> getMedicosFromApi() {
        try {
            String url = ApiUrlsConfig.API_MEDICOS_URL;  // Accedemos a la URL de médicos
            return restTemplate.getForObject(url, List.class);
        } catch (Exception e) {
            throw new CustomRuntimeException(
                    "Error al obtener los médicos desde la API externa",
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "500"
            );
        }
    }
}
