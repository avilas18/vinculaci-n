package com.ug.ec.dao;

import com.ug.ec.domain.AgendamientoCita;
import com.ug.ec.domain.CitaMedica;
import com.ug.ec.domain.Medico;
import com.ug.ec.domain.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AgendamientoCitaDao extends JpaRepository<AgendamientoCita, Long> {
    boolean existsByCitaMedicaAndMedicoAndPaciente(CitaMedica citaMedica, Medico medico, Paciente paciente);
}
