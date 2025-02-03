package com.ug.ec.service;

import com.ug.ec.dao.NacionalidadEtnicaDao;
import com.ug.ec.domain.NacionalidadEtnica;
import com.ug.ec.dto.NacionalidadEtnicaDto;
import com.ug.ec.interfaces.INacionalidadEtnica;
import com.ug.ec.mapper.NacionalidadEtnicaMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NacionalidadEtnicaService implements INacionalidadEtnica {
    @Autowired
    private NacionalidadEtnicaDao nacionalidadEtnicaDao;

    @Autowired
    private NacionalidadEtnicaMapper nacionalidadEtnicaMapper;

    @Override
    public List<NacionalidadEtnicaDto> getAll() {
        List<NacionalidadEtnica> nacionalidadesEtnicas = nacionalidadEtnicaDao.findAll();
        return nacionalidadEtnicaMapper.toNacionalidadesEtnicasDtos(nacionalidadesEtnicas);
    }

    @Override
    public NacionalidadEtnicaDto getById(Long id) {
        NacionalidadEtnica nacionalidadEtnica = nacionalidadEtnicaDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Id de la nacionalidad etnica no encontrado"));
        return nacionalidadEtnicaMapper.toNacionalidadEtnicaDto(nacionalidadEtnica);
    }

    @Override
    public NacionalidadEtnicaDto create(NacionalidadEtnicaDto nacionalidadEtnicaDto) {
        NacionalidadEtnica nacionalidadEtnica = nacionalidadEtnicaMapper.toNacionalidadEtnica(nacionalidadEtnicaDto);
        NacionalidadEtnica newNacionalidadEtnica = nacionalidadEtnicaDao.save(nacionalidadEtnica);
        return nacionalidadEtnicaMapper.toNacionalidadEtnicaDto(newNacionalidadEtnica);
    }

    @Override
    public NacionalidadEtnicaDto update(Long id, NacionalidadEtnicaDto nacionalidadEtnicaDto) {
        NacionalidadEtnica nacionalidadEtnica = nacionalidadEtnicaDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Id de la nacionalidad etnica no encontrado"));

        nacionalidadEtnica.setNombreNacionalidadEtnica(nacionalidadEtnicaDto.getNombreNacionalidadEtnica());
        nacionalidadEtnica.setEstado(nacionalidadEtnicaDto.getEstado());

        NacionalidadEtnica updatedNacionalidadEtnica = nacionalidadEtnicaDao.save(nacionalidadEtnica);

        return nacionalidadEtnicaMapper.toNacionalidadEtnicaDto(updatedNacionalidadEtnica);
    }

    @Override
    public void delete(Long id) {
        if (nacionalidadEtnicaDao.existsById(id)) {
            nacionalidadEtnicaDao.deleteById(id);
        } else {
            throw new RuntimeException("Id de la nacionalidad etnica encontrado");
        }
    }
}
