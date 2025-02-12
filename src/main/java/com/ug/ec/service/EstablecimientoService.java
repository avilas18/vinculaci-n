package com.ug.ec.service;

import com.ug.ec.config.ApiUrlsConfig;
import com.ug.ec.dao.EstablecimientoDao;
import com.ug.ec.domain.Establecimiento;
import com.ug.ec.dto.establecimiento.EstablecimientoDto;
import com.ug.ec.exception.CustomRuntimeException;
import com.ug.ec.interfaces.IEstablecimiento;
import com.ug.ec.mapper.EstablecimientoMapper;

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
public class EstablecimientoService implements IEstablecimiento {
    @Autowired
    private EstablecimientoDao establecimientoDao;

    @Autowired
    private EstablecimientoMapper establecimientoMapper;

    @Autowired
    private RestTemplate restTemplate;  // Inyectar RestTemplate


    @Override
    public List<EstablecimientoDto> getAll() {
        try {
            List<Establecimiento> establecimientos = establecimientoDao.findAll();
            if (establecimientos.isEmpty()) {
                // Si no hay establecimientos en la base de datos, obtenemos desde la API externa
                return getEstablecimientosFromApi();
            }
            return establecimientoMapper.toDtos(establecimientos);
        } catch (RuntimeException e) {
            throw new CustomRuntimeException(
                    e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "500"
            );
        }
    }

    private List<EstablecimientoDto> getEstablecimientosFromApi() {
        try {
            // Usamos la URL estática de la clase ApiUrlsConfig
            String url = ApiUrlsConfig.API_ESTABLECIMIENTOS_URL;  // Accedemos a la URL de establecimientos
            return restTemplate.getForObject(url, List.class);
        } catch (Exception e) {
            throw new CustomRuntimeException(
                    "Error al obtener los establecimientos desde la API externa",
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "500"
            );
        }
    }

    @Override
    public EstablecimientoDto getById(long id) {
        Establecimiento establecimiento = establecimientoDao.findById(id)
                .orElseThrow(() ->
                        new CustomRuntimeException(
                                "Registro no encontrado",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );

        return establecimientoMapper.toDto(establecimiento);
    }

    @Override
    @Transactional
    public EstablecimientoDto create(EstablecimientoDto dto) {
        try {
            Establecimiento establecimiento = establecimientoMapper.toEntity(dto);
            Establecimiento newEstablecimiento = establecimientoDao.save(establecimiento);

            return establecimientoMapper.toDto(newEstablecimiento);

        } catch (RuntimeException e) {
            throw new CustomRuntimeException(
                    e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "500"
            );
        }

    }

    @Override
    @Transactional
    public EstablecimientoDto update(EstablecimientoDto dto) {
        Establecimiento establecimientoSearch = establecimientoDao.findById(dto.getId())
                .orElseThrow(
                        () -> new CustomRuntimeException(
                                "Registro no encontrado",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );

        Establecimiento beforeUpdate = new Establecimiento();
        BeanUtils.copyProperties(establecimientoSearch, beforeUpdate);

        fieldsUpdate(establecimientoSearch, dto);

        if(!establecimientoSearch.equals(beforeUpdate)) {
            Establecimiento establecimientoUpdate = establecimientoDao.save(establecimientoSearch);
            return establecimientoMapper.toDto(establecimientoUpdate);
        }

        return establecimientoMapper.toDto(establecimientoSearch);

    }

    @Override
    public void fieldsUpdate(Establecimiento destino, EstablecimientoDto origen) {
        Optional.ofNullable(origen.getEstablecimientoSalud()).ifPresent(destino::setEstablecimientoSalud);
        Optional.ofNullable(origen.getEstado()).ifPresent(destino::setEstado);
        Optional.of(origen.getUnicodigo()).ifPresent(destino::setUnicodigo);
        Optional.ofNullable(origen.getInstitucionSistema()).ifPresent(destino::setInstitucionSistema);
    }

    @Override
    public void delete(Long id) {
        Establecimiento establecimiento = establecimientoDao.findById(id)
                .orElseThrow(
                        () -> new CustomRuntimeException(
                                "Registro no encontrado",
                                HttpStatus.NOT_FOUND,
                                "404"
                        )
                );

        establecimientoDao.deleteById(id);
    }
}