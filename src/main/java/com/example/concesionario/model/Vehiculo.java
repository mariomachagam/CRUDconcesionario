package com.example.concesionario.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(
        name = "vehiculos",
        uniqueConstraints = @UniqueConstraint(columnNames = "matricula")
)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Vehiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String matricula;

    private String modelo;
    private String marca;

    @ManyToOne
    @JoinColumn(name = "propietario_id")
    private Propietario propietario;
}

