package com.ug.ec.service;

import com.ug.ec.dao.MedicoDao;
import com.ug.ec.dao.PersonaDao;
import com.ug.ec.dao.UsuarioDao;
import com.ug.ec.domain.Medico;
import com.ug.ec.domain.Persona;
import com.ug.ec.domain.Usuario;
import com.ug.ec.dto.PersonaDto;
import com.ug.ec.dto.medico.MedicoDto;
import com.ug.ec.dto.medico.MedicoSaveDto;
import com.ug.ec.dto.usuario.UsuarioDto;
import com.ug.ec.interfaces.IMedico;
import com.ug.ec.mapper.MedicoMapper;
import com.ug.ec.mapper.PersonaMapper;
import com.ug.ec.mapper.UsuarioMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicoService implements IMedico {
    @Autowired
    private MedicoDao medicoDao;
    @Autowired
    private PersonaDao personaDao;
    @Autowired
    private UsuarioDao usuarioDao;

    @Autowired
    private MedicoMapper medicoMapper;
    @Autowired
    private PersonaMapper personaMapper;
    @Autowired
    private UsuarioMapper usuarioMapper;

    @Override
    public List<MedicoDto> getAll() {
        List<Medico> medicos = medicoDao.findAll();

        if(medicos.isEmpty()) return null;

        return medicoMapper.toMedicosDtos(medicos);
    }

    @Override
    public MedicoDto getById(Long id) {
        Medico medico = medicoDao.findById(id)
                .orElse(null);

        if(medico == null) return null;

        return medicoMapper.toMedicoDto(medico);
    }

    @Override
    public MedicoDto create(MedicoSaveDto medicoSaveDto) {
        // BUSCAMOS LAS RELACIONES
        Persona persona = personaDao.findById(medicoSaveDto.getPersona().getId()).orElse(null);
        Usuario usuario = usuarioDao.findById(medicoSaveDto.getUsuario().getId()).orElse(null);

        // MAPEAMOS MEDICO SAVE DTO A ENTIDAD MEDICO
        Medico medico = medicoMapper.toMedico(medicoSaveDto);

        // SETEAMOS LAS RELACIONES PERSONA - USUARIO
        medico.setPersona(persona);
        medico.setUsuario(usuario);

        // GUARDAMOS EL NUEVO MEDICO
        Medico newMedico = medicoDao.save(medico);

        // RETORNAMOS EL MEDICO MAPEADO
        return medicoMapper.toMedicoDto(newMedico);
    }

    @Override
    public MedicoDto update(MedicoSaveDto medicoSaveDto) {
        boolean isPresent = medicoDao.findById(medicoSaveDto.getId()).isPresent();

        if(!isPresent) return null;

        Medico medico = medicoMapper.toMedico(medicoSaveDto);

        // BUSCAMOS RELACIONES
        Persona persona = personaDao.findById(medicoSaveDto.getPersona().getId()).orElse(null);
        Usuario usuario = usuarioDao.findById(medicoSaveDto.getUsuario().getId()).orElse(null);

        // ASIGNAMOS RELACIONES SI ESTÁN PRESENTES
        if (persona != null) {
            PersonaDto personaDto = medicoSaveDto.getPersona();
            medico.setPersona(personaMapper.toPersona(personaDto));
        }

        if (usuario != null) {
            UsuarioDto usuarioDto = medicoSaveDto.getUsuario();
            medico.setUsuario(usuarioMapper.toUsuario(usuarioDto));
        }

        // ACTUALIZAMOS LOS DATOS
        Medico medicoUpdate = medicoDao.save(medico);

        return medicoMapper.toMedicoDto(medicoUpdate);
    }

    @Override
    public void delete(Long id) {
        Medico medico = medicoDao.findById(id).orElse(null);

        if (medico == null) return;

        medicoDao.delete(medico);
    }
}
