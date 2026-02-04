package com.example.concesionario.service;

import com.example.concesionario.model.Propietario;
import com.example.concesionario.repository.PropietarioRepository;
import com.example.concesionario.repository.VehiculoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor

public class PropietarioService {

    private final PropietarioRepository propietarioRepository;
    private final VehiculoRepository vehiculoRepository;

    public List<Propietario> listar(){
        return propietarioRepository.findAll();
    }

    public Propietario buscarPorId(Long id){
        return propietarioRepository.findById(id).orElse(null);
    }

    public void guardar(Propietario propietario){
        if(propietarioRepository.existsByDni(propietario.getDni()))
        {
            throw new RuntimeException("Ya hay un propietario con el DNI");
        }
        //haga un cribado por DNI
         propietarioRepository.save(propietario);
    }

    public void eliminar(Long id) {

        Propietario propietario = propietarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Propietario no encontrado"));

        if (vehiculoRepository.countByPropietario(propietario) > 0) {
            throw new RuntimeException("No se puede eliminar: tiene vehículos");
        }

        propietarioRepository.delete(propietario);
    }
    public Optional<Propietario> buscarPorDni(String dni){
        return propietarioRepository.findByDni(dni);
    }




}
