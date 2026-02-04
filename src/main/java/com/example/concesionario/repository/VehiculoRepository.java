package com.example.concesionario.repository;

import com.example.concesionario.model.Propietario;
import com.example.concesionario.model.Vehiculo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface VehiculoRepository extends JpaRepository<Vehiculo, Long> {

    boolean existsByMatricula(String matricula);

    long countByPropietario(Propietario propietario);

    Optional<Vehiculo> findByMatricula(String matricula);
}
