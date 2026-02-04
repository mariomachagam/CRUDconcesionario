package com.example.concesionario.controller;

import com.example.concesionario.model.Vehiculo;
import com.example.concesionario.service.PropietarioService;
import com.example.concesionario.service.VehiculoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Optional;

@Controller
@RequestMapping("/vehiculos")
@RequiredArgsConstructor

public class VehiculoController {

    private final VehiculoService service;
    private final PropietarioService propietarioService;


    @GetMapping
    public  String listar(Model model){
        model.addAttribute("vehiculos",service.listar());
        model.addAttribute("vehiculo",new Vehiculo());
        model.addAttribute("propietarios",propietarioService.listar());
        return "vehiculos";
    }
    @PostMapping("/guardar")
    public String guardar(Vehiculo vehiculo, Model model) {
        try {
            service.guardar(vehiculo);
            return "redirect:/vehiculos";
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("vehiculos", service.listar());
            model.addAttribute("vehiculo", new Vehiculo());
            model.addAttribute("propietarios", propietarioService.listar());
            return "vehiculos"; // 👈 CLAVE
        }
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return "redirect:/vehiculos";
    }

    @GetMapping("/buscar")
    public String buscarPorMatricula(String matricula, Model model){
        Optional<Vehiculo> vehiculo = service.buscarPorMatricula(matricula);
        model.addAttribute("vehiculo", vehiculo.orElse(null));
        return "index"; // O la vista que quieras mostrar el resultado
    }
}