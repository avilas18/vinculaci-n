package com.ug.ec.service;

import com.ug.ec.config.ApiUrlsConfig;
import com.ug.ec.dao.ParroquiaDao;
import com.ug.ec.dao.CantonDao;
import com.ug.ec.domain.Parroquia;
import com.ug.ec.domain.Canton;
import com.ug.ec.dto.parroquia.ParroquiaCreateDto;
import com.ug.ec.dto.parroquia.ParroquiaDto;
import com.ug.ec.dto.parroquia.ParroquiaSearchDto;
import com.ug.ec.dto.parroquia.ParroquiaUpdateDto;
import com.ug.ec.exception.CustomRuntimeException;
import com.ug.ec.interfaces.IParroquia;
import com.ug.ec.mapper.ParroquiaMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;

@Service
public class ParroquiaService implements IParroquia {

    @Autowired
    private ParroquiaDao parroquiaDao;

    @Autowired
    private CantonDao cantonDao;

    @Autowired
    private ParroquiaMapper parroquiaMapper;

    @Autowired
    private RestTemplate restTemplate;

    @Override
    public List<ParroquiaDto> getAll() {
        try {
            List<Parroquia> parroquias = parroquiaDao.findAll();
            return parroquiaMapper.toDtos(parroquias);
        } catch (RuntimeException e) {
            throw new CustomRuntimeException(
                    "Error al obtener las parroquias",
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "500"
            );
        }
    }

    @Override
    public ParroquiaSearchDto getById(Long id) {
        Parroquia parroquia = parroquiaDao.findById(id)
                .orElseThrow(() -> new CustomRuntimeException(
                        "Registro no encontrado",
                        HttpStatus.NOT_FOUND,
                        "404"
                ));

        return parroquiaMapper.toSearchDto(parroquia); // Asegúrate de que el mapper lo convierta a ParroquiaSearchDto
    }


    @Override
    @Transactional
    public ParroquiaDto create(ParroquiaCreateDto dto) {
        try {
            Canton canton = cantonDao.findById(dto.getCanton())
                    .orElseThrow(() -> new CustomRuntimeException(
                            "El cantón ingresado no existe",
                            HttpStatus.NOT_FOUND,
                            "404"
                    ));

            Parroquia parroquia = parroquiaMapper.toEntity(dto);
            parroquia.setCanton(canton);
            Parroquia newParroquia = parroquiaDao.save(parroquia);

            return parroquiaMapper.toDto(newParroquia);
        } catch (RuntimeException e) {
            throw new CustomRuntimeException(
                    "Error al crear la parroquia",
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "500"
            );
        }
    }

    @Override
    @Transactional
    public ParroquiaDto update(ParroquiaUpdateDto dto) {
        Parroquia parroquiaSearch = parroquiaDao.findById(dto.getId())
                .orElseThrow(() -> new CustomRuntimeException(
                        "Registro no encontrado",
                        HttpStatus.NOT_FOUND,
                        "404"
                ));

        Parroquia beforeUpdate = new Parroquia();
        BeanUtils.copyProperties(parroquiaSearch, beforeUpdate);

        fieldsUpdate(parroquiaSearch, dto);

        if (!parroquiaSearch.equals(beforeUpdate)) {
            Parroquia parroquiaUpdate = parroquiaDao.save(parroquiaSearch);
            return parroquiaMapper.toDto(parroquiaUpdate);
        }

        return parroquiaMapper.toDto(parroquiaSearch);
    }

    @Override
    public void fieldsUpdate(Parroquia destino, ParroquiaUpdateDto origen) {
        Optional.ofNullable(origen.getNombreParroquia()).ifPresent(destino::setNombreParroquia);
        Optional.ofNullable(origen.getEstado()).ifPresent(destino::setEstado);
        Optional.ofNullable(origen.getCanton()).ifPresent(id -> {
            destino.setCanton(
                    cantonDao.findById(id).orElseThrow(() -> new CustomRuntimeException(
                            "El cantón ingresado no existe",
                            HttpStatus.NOT_FOUND,
                            "404"
                    ))
            );
        });
    }

    @Override
    public void delete(Long id) {
        Parroquia parroquia = parroquiaDao.findById(id)
                .orElseThrow(() -> new CustomRuntimeException(
                        "Registro no encontrado",
                        HttpStatus.NOT_FOUND,
                        "404"
                ));

        parroquiaDao.delete(parroquia);
    }

    // Método para obtener las parroquias desde una API externa usando RestTemplate
    public List<ParroquiaDto> getParroquiasFromApi() {
        try {
            String url = ApiUrlsConfig.API_PARROQUIAS_URL;
            return restTemplate.getForObject(url, List.class);
        } catch (Exception e) {
            throw new CustomRuntimeException(
                    "Error al obtener las parroquias desde la API externa",
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "500"
            );
        }
    }
}
