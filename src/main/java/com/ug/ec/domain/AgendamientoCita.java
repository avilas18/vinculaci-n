package com.ug.ec.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Data;

import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Date;

@Data
@Entity
@Table(name = "agendamiento_citas")
public class AgendamientoCita {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_agendamiento_cita")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_cita_medica")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private CitaMedica citaMedica;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_medico")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Medico medico;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_paciente")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Paciente paciente;

    private LocalDateTime fechaAgendamiento;

    private LocalTime hora;

    private LocalDate fechaCita;

}
