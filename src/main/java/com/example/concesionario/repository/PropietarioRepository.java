package com.example.concesionario.repository;

import com.example.concesionario.model.Propietario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

import java.util.List;

public interface PropietarioRepository extends JpaRepository<Propietario,Long> {

    boolean existsByDni(String dni);
    Optional<Propietario> findByDni(String dni);

}

