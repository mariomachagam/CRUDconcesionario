package com.example.concesionario.controller;

import com.example.concesionario.model.Propietario;
import com.example.concesionario.model.Vehiculo;
import com.example.concesionario.service.PropietarioService;
import com.example.concesionario.service.VehiculoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class SearchController {

    private final PropietarioService propietarioService;
    private final VehiculoService vehiculoService;

    // Endpoint unificado para buscar por DNI o matrícula
    @GetMapping("/buscar")
    public String buscar(String dni, String matricula, Model model) {

        // Si viene DNI
        if (dni != null && !dni.isEmpty()) {
            Propietario propietario = propietarioService.buscarPorDni(dni).orElse(null);
            model.addAttribute("propietario", propietario);
        }

        // Si viene matrícula
        if (matricula != null && !matricula.isEmpty()) {
            Vehiculo vehiculo = vehiculoService.buscarPorMatricula(matricula).orElse(null);
            model.addAttribute("vehiculo", vehiculo);
        }

        return "detalle"; // Thymeleaf template donde mostrar resultados
    }
}
