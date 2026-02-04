package com.example.concesionario.service;

import com.example.concesionario.model.Propietario;
import com.example.concesionario.model.Vehiculo;
import com.example.concesionario.repository.VehiculoRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class VehiculoService {

    private final VehiculoRepository vehiculoRepository;

    public List<Vehiculo> listar() {
        return vehiculoRepository.findAll();
    }

    public Vehiculo guardar(Vehiculo vehiculo) {
        if (vehiculoRepository.existsByMatricula(vehiculo.getMatricula())) {
            throw new RuntimeException("La matrícula ya existe");
        }
        return vehiculoRepository.save(vehiculo);
    }

    public void eliminar(Long id) {
        vehiculoRepository.deleteById(id);
    }
    public Optional<Vehiculo> buscarPorMatricula(String matricula){
        return vehiculoRepository.findByMatricula(matricula);
    }
}
