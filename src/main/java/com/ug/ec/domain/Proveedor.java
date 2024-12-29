package com.ug.ec.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Data
@Entity
@Table(name = "proveedores")
  
public class Proveedor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_proveedor")
    private long id;

    @Column(length = 120, nullable = false)
    private String nombreProveedor;
  
    @Column(length = 13, nullable = false)
    private String ruc;
  
    @Column(length = 120, nullable = false)
    private String direccion;

    @Column(length = 10, nullable = false)
    private String celular;

    @Column(length = 50, nullable = false)
    private String ciudad;

    @Column(length = 120, nullable = false)
    private String correo;

    @Column(length = 10, nullable = false)
    private String telefonoVendedor;

    @Column(length = 250, nullable = false)
    private String condicionesEntrega;

    @CreationTimestamp
    @Column(name = "fecha_creacion", updatable = false)
    private LocalDateTime fechaCreacion;

    @UpdateTimestamp
    private LocalDateTime fechaModificacion;

    @OneToMany(mappedBy = "proveedor", cascade = CascadeType.ALL)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    Set<Medicamento> medicamentos = new HashSet<>();

}
