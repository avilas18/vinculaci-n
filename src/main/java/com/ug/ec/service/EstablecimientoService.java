package com.ug.ec.service;

import com.ug.ec.dao.EstablecimientoDao;
import com.ug.ec.domain.Establecimiento;
import com.ug.ec.dto.EstablecimientoDto;
import com.ug.ec.interfaces.IEstablecimiento;
import com.ug.ec.mapper.EstablecimientoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EstablecimientoService implements IEstablecimiento {
    @Autowired
    private EstablecimientoDao establecimientoDao;

    @Autowired
    private EstablecimientoMapper establecimientoMapper;

    @Override
    public List<EstablecimientoDto> getAll() {
    	List<Establecimiento> establecimientos = establecimientoDao.findAll();
        return establecimientoMapper.toEstablecimientoDtos(establecimientos);
    }

    @Override
    public EstablecimientoDto getById(long id) {
    	Optional<Establecimiento> establecimiento = establecimientoDao.findById(id);
        return establecimiento.map(establecimientoMapper::toEstablecimientoDto).orElse(null);
    }

    @Override
    public EstablecimientoDto create(EstablecimientoDto establecimientoDto) {
    	Establecimiento establecimiento = establecimientoMapper.toEstablecimiento(establecimientoDto);
        establecimiento = establecimientoDao.save(establecimiento);
        return establecimientoMapper.toEstablecimientoDto(establecimiento);
    }

    @Override
    public EstablecimientoDto update(Long id, EstablecimientoDto establecimientoDto) {
    	/*POR IMPLEMENTAR METODO DE ACTUALIZACION*/   
    	/*Optional<Establecimiento> optionalEstablecimiento = establecimientoDao.findById(id);
    	    if (optionalEstablecimiento.isPresent()) {
    	        Establecimiento establecimientoExistente = optionalEstablecimiento.get();
    	        
    	        establecimientoExistente.setInstitucionSistema(establecimientoDto.getBy());
    	        establecimientoExistente.setEstablecimientoSalud(establecimientoDto.getEstablecimientoSalud());
    	        establecimientoExistente.setUnicodigo(establecimientoDto.getUnicodigo());
    	        establecimientoExistente.setEstado(establecimientoDto.getEstado());
    	        
    	        Establecimiento establecimientoActualizado = establecimientoDao.save(establecimientoExistente);
    	        
    	        return establecimientoMapper.toEstablecimientoDto(establecimientoActualizado);
    	    } else {
    	        return null;
    	    }*/
        return null;

    }

    @Override
    public void delete(Long id) {
        establecimientoDao.deleteById(id);

    }
}
