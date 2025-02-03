package com.ug.ec.service;

import com.ug.ec.dao.RecetaDao;
import com.ug.ec.domain.Receta;
import com.ug.ec.dto.RecetaDto;
import com.ug.ec.interfaces.IReceta;
import com.ug.ec.mapper.RecetaMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecetaService implements IReceta {
    @Autowired
    private RecetaDao recetaDao;

    @Autowired
    private RecetaMapper recetaMapper;

    @Override
    public List<RecetaDto> getAll() {
        List<Receta> recetas = recetaDao.findAll();
        return recetaMapper.toRecetaDtos(recetas);
    }

    @Override
    public RecetaDto getById(Long id) {
        Receta receta = recetaDao.findById(id).orElse(null);
        return (receta != null) ? recetaMapper.toRecetaDto(receta) : null;
    }

    @Override
    public RecetaDto create(RecetaDto recetaDto) {
        Receta receta = recetaMapper.toReceta(recetaDto);
        Receta savedReceta = recetaDao.save(receta);
        return recetaMapper.toRecetaDto(savedReceta);
    }

    @Override
    public RecetaDto update(Long id, RecetaDto recetaDto) {
        Receta recetaExistente = recetaDao.findById(id).orElse(null);
        if (recetaExistente != null) {
            recetaExistente.setObservaciones(recetaDto.getObservaciones());
            recetaExistente.setEstado(recetaDto.getEstado());
            recetaExistente.setIndicaciones(recetaDto.getIndicaciones());
            recetaExistente.setPaciente(recetaDto.getIdPaciente());
            Receta updatedReceta = recetaDao.save(recetaExistente);
            return recetaMapper.toRecetaDto(updatedReceta);
        }
        return null;
    }

    @Override
    public void delete(Long id) {
        recetaDao.deleteById(id);
    }
}
