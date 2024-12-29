package com.ug.ec.service;

import com.ug.ec.dao.BarrioDao;
import com.ug.ec.domain.Barrio;
import com.ug.ec.dto.BarrioDto;
import com.ug.ec.mapper.BarrioMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BarrioService {

    @Autowired
    private BarrioDao barrioDao;

    @Autowired
    private BarrioMapper barrioMapper;

    /**
     * Obtiene todos los barrios.
     *
     * @return Lista de BarrioDto o null si no hay datos.
     */
    public List<BarrioDto> getAll() {
        List<Barrio> barrios = barrioDao.findAll();

        if (barrios.isEmpty()) {
            return null;
        }

        return barrioMapper.toBarrioDtos(barrios);
    }

    /**
     * Obtiene un barrio por ID.
     *
     * @param id Identificador del barrio.
     * @return BarrioDto o null si no se encuentra.
     */
    public BarrioDto getById(Long id) {
        Barrio barrio = barrioDao.findById(id).orElse(null);

        if (barrio == null) {
            return null;
        }

        return barrioMapper.toBarrioDto(barrio);
    }

    /**
     * Crea un nuevo barrio.
     *
     * @param barrioDto Datos del barrio.
     * @return BarrioDto creado.
     */
    public BarrioDto create(BarrioDto barrioDto) {
        Barrio barrio = barrioMapper.toBarrio(barrioDto);
        Barrio newBarrio = barrioDao.save(barrio);
        return barrioMapper.toBarrioDto(newBarrio);
    }

    /**
     * Actualiza un barrio existente.
     *
     * @param id        Identificador del barrio a actualizar.
     * @param barrioDto Datos del barrio actualizado.
     * @return BarrioDto actualizado o null si no se encuentra.
     */
    public BarrioDto update(Long id, BarrioDto barrioDto) {
        if (!barrioDao.existsById(id)) {
            return null;
        }

        Barrio barrio = barrioMapper.toBarrio(barrioDto);
        //barrio.setId(id); // Aseguramos que el ID sea el correcto
        Barrio updatedBarrio = barrioDao.save(barrio);

        return barrioMapper.toBarrioDto(updatedBarrio);
    }

    /**
     * Elimina un barrio por ID.
     *
     * @param id Identificador del barrio a eliminar.
     */
    public void delete(Long id) {
        if (barrioDao.existsById(id)) {
            barrioDao.deleteById(id);
        }
    }
}