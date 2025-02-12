package com.ug.ec.service;

import com.ug.ec.dao.NacionalidadEtnicaDao;
import com.ug.ec.dao.PuebloDao;
import com.ug.ec.domain.NacionalidadEtnica;
import com.ug.ec.domain.Pueblo;
import com.ug.ec.dto.nacionalidad_etnica.NacionalidadEtnicaCreateDto;
import com.ug.ec.dto.nacionalidad_etnica.NacionalidadEtnicaDto;
import com.ug.ec.dto.nacionalidad_etnica.NacionalidadEtnicaSearchDto;
import com.ug.ec.dto.nacionalidad_etnica.NacionalidadEtnicaUpdateDto;
import com.ug.ec.dto.pueblo.PuebloDto;
import com.ug.ec.exception.CustomRuntimeException;
import com.ug.ec.interfaces.INacionalidadEtnica;
import com.ug.ec.mapper.NacionalidadEtnicaMapper;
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
public class NacionalidadEtnicaService implements INacionalidadEtnica {
    @Autowired
    private NacionalidadEtnicaDao nacionalidadEtnicaDao;
    @Autowired
    private PuebloDao puebloDao;

    @Autowired
    private NacionalidadEtnicaMapper nacionalidadEtnicaMapper;

    @Autowired
    private RestTemplate restTemplate;  // Asegúrate de tener RestTemplate configurado

    @Override
    public List<NacionalidadEtnicaDto> getAll() {
        try {
            List<NacionalidadEtnica> nacionalidadesEtnicas = nacionalidadEtnicaDao.findAll();
            return nacionalidadEtnicaMapper.toDtos(nacionalidadesEtnicas);
        } catch (RuntimeException e) {
            throw new CustomRuntimeException(
                    e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "500"
            );
        }
    }

    @Override
    public NacionalidadEtnicaSearchDto getById(Long id) {
        NacionalidadEtnica nacionalidadEtnica = nacionalidadEtnicaDao.findById(id)
                .orElseThrow(() -> new CustomRuntimeException(
                        "Registro no encontrado",
                        HttpStatus.NOT_FOUND,
                        "404"
                ));

        return nacionalidadEtnicaMapper.toSearchDto(nacionalidadEtnica);
    }

    @Override
    @Transactional
    public NacionalidadEtnicaDto create(NacionalidadEtnicaCreateDto dto) {
        Pueblo pueblo = puebloDao.findById(dto.getPueblo())
                .orElseThrow(() -> new CustomRuntimeException(
                        "El pueblo ingresado no existe",
                        HttpStatus.NOT_FOUND,
                        "404"
                ));

        NacionalidadEtnica nacionalidadEtnica = nacionalidadEtnicaMapper.toEntity(dto);
        nacionalidadEtnica.setPueblo(pueblo);

        NacionalidadEtnica newNacionalidadEtnica = nacionalidadEtnicaDao.save(nacionalidadEtnica);
        return nacionalidadEtnicaMapper.toDto(newNacionalidadEtnica);
    }

    @Override
    @Transactional
    public NacionalidadEtnicaDto update(NacionalidadEtnicaUpdateDto dto) {
        NacionalidadEtnica nacionalidadEtnicaSearch = nacionalidadEtnicaDao.findById(dto.getId())
                .orElseThrow(() -> new CustomRuntimeException(
                        "Registro no encontrado",
                        HttpStatus.NOT_FOUND,
                        "404"
                ));

        NacionalidadEtnica beforeUpdate = new NacionalidadEtnica();
        BeanUtils.copyProperties(nacionalidadEtnicaSearch, beforeUpdate);

        fieldsUpdate(nacionalidadEtnicaSearch, dto);

        if (!nacionalidadEtnicaSearch.equals(beforeUpdate)) {
            NacionalidadEtnica nacionalidadEtnicaUpdate = nacionalidadEtnicaDao.save(nacionalidadEtnicaSearch);
            return nacionalidadEtnicaMapper.toDto(nacionalidadEtnicaUpdate);
        }

        return nacionalidadEtnicaMapper.toDto(nacionalidadEtnicaSearch);
    }

    @Override
    public void fieldsUpdate(NacionalidadEtnica destino, NacionalidadEtnicaUpdateDto origen) {
        Optional.ofNullable(origen.getPueblo()).ifPresent(id -> {
            destino.setPueblo(
                    puebloDao.findById(id).orElseThrow(() -> new CustomRuntimeException(
                            "El pueblo ingresado no existe",
                            HttpStatus.NOT_FOUND,
                            "404"
                    ))
            );
        });

        Optional.ofNullable(origen.getNombreNacionalidadEtnica()).ifPresent(destino::setNombreNacionalidadEtnica);
        Optional.ofNullable(origen.getEstado()).ifPresent(destino::setEstado);
    }

    @Override
    public void delete(Long id) {
        NacionalidadEtnica nacionalidadEtnica = nacionalidadEtnicaDao.findById(id)
                .orElseThrow(() -> new CustomRuntimeException(
                        "Registro no encontrado",
                        HttpStatus.NOT_FOUND,
                        "404"
                ));

        nacionalidadEtnicaDao.delete(nacionalidadEtnica);
    }

    // Nuevo método que obtiene los datos desde la API externa
    public List<NacionalidadEtnicaDto> getNacionalidadesFromApi() {
        try {
            String url = ApiUrlsConfig.API_NACIONALIDADES_ETNICAS_URL;  // Accedemos a la URL de nacionalidades
            return restTemplate.getForObject(url, List.class);
        } catch (Exception e) {
            throw new CustomRuntimeException(
                    "Error al obtener las nacionalidades desde la API externa",
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "500"
            );
        }
    }
}
