package com.ug.ec.domain;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "pueblos")
public class Pueblo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_pueblo")
    private Long id;

    @Column(length = 100)
    private String nombrePueblo;
}
