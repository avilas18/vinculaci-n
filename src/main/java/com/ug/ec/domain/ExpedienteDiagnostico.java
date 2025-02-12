package com.ug.ec.domain;

import jakarta.persistence.*;
import lombok.Data;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "expedientes_diagnosticos")
public class ExpedienteDiagnostico {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_expediente_diagnostico")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "id_expediente")
    private Expediente expediente;

    @ManyToOne
    @JoinColumn(name = "id_medico")
    private Medico medico;

    @Column(length = 3, nullable = false)
    private String edad;

    @Column(length = 3, nullable = false)
    private String peso;

    @Column(length = 4, nullable = false)
    private String altura;

    @Column(length = 8, nullable = false)
    private String presionArterial;

    @CreationTimestamp
    @Column(name = "fecha_creacion", updatable = false)
    private LocalDateTime fechaCreacion;

    @UpdateTimestamp
    private LocalDateTime fechaModificacion;

}