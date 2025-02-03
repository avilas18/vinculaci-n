package com.ug.ec.service;

import com.ug.ec.dao.AgendamientoCitaDao;
import com.ug.ec.domain.AgendamientoCita;
import com.ug.ec.dto.AgendamientoCitaDto;
import com.ug.ec.interfaces.IAgendamientoCita;
import com.ug.ec.mapper.AgendamientoCitaMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AgendamientoCitaService implements IAgendamientoCita {
    @Autowired
    private AgendamientoCitaDao agendamientoCitaDao;

    @Autowired
    private AgendamientoCitaMapper citaMapper;

    @Override
    public List<AgendamientoCitaDto> getAll() {
        List<AgendamientoCita> agendamientoCitas = agendamientoCitaDao.findAll();

        if(agendamientoCitas.isEmpty()) return null;

        return citaMapper.toAgendamientoCitasDtos(agendamientoCitas);
    }

    @Override
    public AgendamientoCitaDto getById(Long id) {
        AgendamientoCita agendamientoCita = agendamientoCitaDao.findById(id)
                .orElse(null);

        if(agendamientoCita == null) return null;

        return citaMapper.toAgendamientoCitaDto(agendamientoCita);
    }

    @Override
    public AgendamientoCitaDto create(AgendamientoCitaDto agendamientoCitaDto) {
        AgendamientoCita agendamientoCita = citaMapper.toAgendamientoCita(agendamientoCitaDto);
        AgendamientoCita newAgendamientoCita = agendamientoCitaDao.save(agendamientoCita);
        return citaMapper.toAgendamientoCitaDto(newAgendamientoCita);
    }

    @Override
    public AgendamientoCitaDto update(Long id, AgendamientoCitaDto agendamientoCitaDto) {
        boolean isPresent = agendamientoCitaDao.findById(agendamientoCitaDto.getId()).isPresent();

        if(!isPresent) return null;

        AgendamientoCita agendamientoCita = citaMapper.toAgendamientoCita(agendamientoCitaDto);
        AgendamientoCita agendamientoCitaUpdate = agendamientoCitaDao.save(agendamientoCita);

        return citaMapper.toAgendamientoCitaDto(agendamientoCitaUpdate);
    }

    @Override
    public void delete(Long id) {

    }
}
