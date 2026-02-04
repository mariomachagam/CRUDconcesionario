package com.example.concesionario.controller;


import com.example.concesionario.model.Propietario;
import com.example.concesionario.service.PropietarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/propietarios")
@RequiredArgsConstructor

public class PropietarioController {
    private final PropietarioService service;

    @GetMapping
    public  String listar(Model model){
        model.addAttribute("propietarios",service.listar());
        model.addAttribute("propietario",new Propietario());
        return "propietarios";
    }
    @PostMapping("/guardar")
    public String guardar(
            @ModelAttribute Propietario propietario,
            Model model
    ) {
        try {
            service.guardar(propietario);
            return "propietarios";
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("propietario", propietario);
            return "propietarios";
        }
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, Model model) {
        try {
            service.eliminar(id);
            return "redirect:/propietarios";
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("propietarios", service.listar());
            return "propietarios";
        }
    }
    @GetMapping("/buscar")
    public String buscarPorDni(String dni, Model model){
        Optional<Propietario> propietario = service.buscarPorDni(dni);
        model.addAttribute("propietario", propietario.orElse(null));
        return "index"; // O la vista que quieras mostrar el resultado
    }
}
