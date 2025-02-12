package com.ug.ec.service;

import com.ug.ec.dao.EstablecimientoDao;
import com.ug.ec.dao.RegistroAdmisionDao;
import com.ug.ec.dao.UsuarioDao;
import com.ug.ec.domain.Establecimiento;
import com.ug.ec.domain.RegistroAdmision;
import com.ug.ec.domain.Usuario;
import com.ug.ec.dto.registro_admision.RegistroAdmisionCreateDto;
import com.ug.ec.dto.registro_admision.RegistroAdmisionDto;
import com.ug.ec.dto.registro_admision.RegistroAdmisionSearchDto;
import com.ug.ec.dto.registro_admision.RegistroAdmisionUpdateDto;
import com.ug.ec.exception.CustomRuntimeException;
import com.ug.ec.interfaces.IRegistroAdmision;
import com.ug.ec.mapper.RegistroAdmisionMapper;
import com.ug.ec.config.ApiUrlsConfig;  // Importar la clase de configuración
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;

@Service
public class RegistroAdmisionService implements IRegistroAdmision {
    @Autowired
    private RegistroAdmisionDao registroAdmisionDao;

    @Autowired
    private EstablecimientoDao establecimientoDao;

    @Autowired
    private UsuarioDao usuarioDao;

    @Autowired
    private RegistroAdmisionMapper registroAdmisionMapper;

    @Autowired
    private RestTemplate restTemplate;  // Inyección de RestTemplate

    @Override
    public List<RegistroAdmisionDto> getAll() {
        try {
            List<RegistroAdmision> registros = registroAdmisionDao.findAll();
            return registroAdmisionMapper.toDtos(registros);

        } catch (RuntimeException e) {
            throw new CustomRuntimeException(
                    e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "500"
            );
        }
    }

    @Override
    public RegistroAdmisionSearchDto getById(Long id) {
        RegistroAdmision registro = registroAdmisionDao.findById(id)
                .orElseThrow(() -> new CustomRuntimeException(
                        "Registro no encontrado",
                        HttpStatus.NOT_FOUND,
                        "404"
                ));

        return registroAdmisionMapper.toSearchDto(registro);
    }

    @Override
    @Transactional
    public RegistroAdmisionDto create(RegistroAdmisionCreateDto dto) {
        Establecimiento establecimiento = establecimientoDao.findById(dto.getEstablecimiento())
                .orElseThrow(() -> new CustomRuntimeException(
                        "El establecimiento ingresado no existe",
                        HttpStatus.NOT_FOUND,
                        "404"
                ));

        Usuario usuario = usuarioDao.findById(dto.getUsuario())
                .orElseThrow(() -> new CustomRuntimeException(
                        "El usuario ingresado no existe",
                        HttpStatus.NOT_FOUND,
                        "404"
                ));

        RegistroAdmision registro = registroAdmisionMapper.toEntity(dto);
        registro.setEstablecimiento(establecimiento);
        registro.setUsuario(usuario);

        RegistroAdmision savedRegistro = registroAdmisionDao.save(registro);
        return registroAdmisionMapper.toDto(savedRegistro);
    }

    @Override
    @Transactional
    public RegistroAdmisionDto update(RegistroAdmisionUpdateDto dto) {
        RegistroAdmision registroAdmisionSearch = registroAdmisionDao.findById(dto.getId())
                .orElseThrow(() -> new CustomRuntimeException(
                        "Registro no encontrado",
                        HttpStatus.NOT_FOUND,
                        "404"
                ));

        RegistroAdmision beforeUpdate = new RegistroAdmision();
        BeanUtils.copyProperties(registroAdmisionSearch, beforeUpdate);

        fieldsUpdate(registroAdmisionSearch, dto);

        if (!registroAdmisionSearch.equals(beforeUpdate)) {
            RegistroAdmision registroAdmisionUpdate = registroAdmisionDao.save(registroAdmisionSearch);
            return registroAdmisionMapper.toDto(registroAdmisionUpdate);
        }

        return registroAdmisionMapper.toDto(registroAdmisionSearch);
    }

    @Override
    public void fieldsUpdate(RegistroAdmision destino, RegistroAdmisionUpdateDto origen) {
        Optional.ofNullable(origen.getEstablecimiento()).ifPresent(id -> {
            destino.setEstablecimiento(
                    establecimientoDao.findById(id).orElseThrow(() -> new CustomRuntimeException(
                            "El establecimiento ingresado no existe",
                            HttpStatus.NOT_FOUND,
                            "404"
                    ))
            );
        });

        Optional.ofNullable(origen.getUsuario()).ifPresent(id -> {
            destino.setUsuario(
                    usuarioDao.findById(id).orElseThrow(() -> new CustomRuntimeException(
                            "El usuario ingresado no existe",
                            HttpStatus.NOT_FOUND,
                            "404"
                    ))
            );
        });

        Optional.ofNullable(origen.getFechaAdmision()).ifPresent(destino::setFechaAdmision);
        Optional.ofNullable(origen.getObservacion()).ifPresent(destino::setObservacion);
    }

    @Override
    public void delete(Long id) {
        RegistroAdmision registro = registroAdmisionDao.findById(id)
                .orElseThrow(() -> new CustomRuntimeException(
                        "Registro no encontrado",
                        HttpStatus.NOT_FOUND,
                        "404"
                ));

        registroAdmisionDao.delete(registro);
    }

    // Nuevo método para obtener los registros de admisión desde una API externa
    public List<RegistroAdmisionDto> getRegistrosFromApi() {
        try {
            String url = ApiUrlsConfig.API_REGISTROS_ADMISION_URL;  // Acceder a la URL desde la configuración
            return restTemplate.getForObject(url, List.class);
        } catch (Exception e) {
            throw new CustomRuntimeException(
                    "Error al obtener los registros desde la API externa",
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "500"
            );
        }
    }
}
