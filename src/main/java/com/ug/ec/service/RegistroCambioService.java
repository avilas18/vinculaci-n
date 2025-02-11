package com.ug.ec.service;

import com.ug.ec.dao.RegistroCambioDao;
import com.ug.ec.domain.RegistroCambio;
import com.ug.ec.dto.registro_cambio.RegistroCambioDto;
import com.ug.ec.interfaces.IRegistroCambio;
import com.ug.ec.mapper.RegistroCambioMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RegistroCambioService implements IRegistroCambio {
    @Autowired
    private RegistroCambioDao registroCambioDao;

    @Autowired
    private RegistroCambioMapper registroCambioMapper;

    @Override
    public List<RegistroCambioDto> getAll() {
        List<RegistroCambio> registros = registroCambioDao.findAll();
        return registroCambioMapper.toRegistroCambioDtos(registros);
    }

    @Override
    public RegistroCambioDto getById(Long id) {
        RegistroCambio registro = registroCambioDao.findById(id).orElse(null);
        return (registro != null) ? registroCambioMapper.toRegistroCambioDto(registro) : null;
    }

    @Override
    public RegistroCambioDto create(RegistroCambioDto registroCambioDto) {
        RegistroCambio registro = registroCambioMapper.toRegistroCambio(registroCambioDto);
        RegistroCambio savedRegistro = registroCambioDao.save(registro);
        return registroCambioMapper.toRegistroCambioDto(savedRegistro);
    }

    @Override
    public RegistroCambioDto update(RegistroCambioDto registroCambioDto) {
        RegistroCambio registroExistente = registroCambioDao.findById(
                registroCambioDto.getId()
        ).orElse(null);
        if (registroExistente != null) {
            registroExistente.setFechaRegistro(registroCambioDto.getFechaRegistro());
            registroExistente.setTelefono(registroCambioDto.getTelefono());
            registroExistente.setIdProvincia(registroCambioDto.getIdProvincia());
            registroExistente.setIdCanton(registroCambioDto.getIdCanton());
            registroExistente.setIdParroquia(registroCambioDto.getIdParroquia());
            registroExistente.setIdBarrio(registroCambioDto.getIdBarrio());
            registroExistente.setCallePrincipal(registroCambioDto.getCallePrincipal());
            registroExistente.setCalleSecundaria(registroCambioDto.getCalleSecundaria());
            registroExistente.setReferenciaLugar(registroCambioDto.getReferenciaLugar());
            registroExistente.setIdSexo(registroCambioDto.getIdSexo());
            registroExistente.setIdNacionalidad(registroCambioDto.getIdNacionalidad());
            registroExistente.setIdNacionalidadEtnica(registroCambioDto.getIdNacionalidadEtnica());
            registroExistente.setIdAutoidentificacionEtnica(registroCambioDto.getIdAutoidentificacionEtnica());
            registroExistente.setIdPueblo(registroCambioDto.getIdPueblo());
            registroExistente.setIdTipoIdentificacion(registroCambioDto.getIdTipoIdentificacion());
            registroExistente.setIdEstadoCivil(registroCambioDto.getIdEstadoCivil());
            registroExistente.setIdEstadoNivelEducacion(registroCambioDto.getIdEstadoNivelEducacion());
            registroExistente.setIdNivelEducacion(registroCambioDto.getIdNivelEducacion());
            registroExistente.setIdTipoEmpresaTrabajo(registroCambioDto.getIdTipoEmpresaTrabajo());
            registroExistente.setIdSeguroSaludPrincipal(registroCambioDto.getIdSeguroSaludPrincipal());
            registroExistente.setIdTipoBonoRecibe(registroCambioDto.getIdTipoBonoRecibe());
            registroExistente.setFechaCambio(registroCambioDto.getFechaCambio());
            registroExistente.setMotivoCambio(registroCambioDto.getMotivoCambio());

            RegistroCambio updatedRegistro = registroCambioDao.save(registroExistente);
            return registroCambioMapper.toRegistroCambioDto(updatedRegistro);
        }
        return null;
    }

    @Override
    public void delete(Long id) {
        registroCambioDao.deleteById(id);
    }
}
