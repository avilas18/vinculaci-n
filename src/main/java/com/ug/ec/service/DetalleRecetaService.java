package com.ug.ec.service;

import com.ug.ec.dao.DetalleRecetaDao;
import com.ug.ec.dto.DetalleRecetaDto;
import com.ug.ec.interfaces.IDetalleReceta;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DetalleRecetaService implements IDetalleReceta {
    @Autowired
    private DetalleRecetaDao detalleRecetaDao;

    @Override
    public List<DetalleRecetaDto> getAll() {
        return List.of();
    }

    @Override
    public DetalleRecetaDto getById(Long id) {
        return null;
    }

    @Override
    public DetalleRecetaDto create(DetalleRecetaDto detalleRecetaDto) {
        return null;
    }

    @Override
    public DetalleRecetaDto update(Long id, DetalleRecetaDto detalleRecetaDto) {
        return null;
    }

    @Override
    public void delete(Long id) {

    }
}
