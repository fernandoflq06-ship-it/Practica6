package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.model.PacienteService;
import com.example.demo.model.Prueba;
import com.example.demo.model.PruebaService;

@Controller
public class PruebaViewController {

    @Autowired
    private PruebaService pruebaService;

    @Autowired
    private PacienteService pacienteService;

    // Devuelve el formulario para añadir una prueba y pasa los pacientes para asociarla
    @GetMapping("/addPrueba")
    public String addPruebaView(Model model) {
        model.addAttribute("prueba", new Prueba());
        model.addAttribute("pacientes", pacienteService.getAllPacientes());
        return "addPrueba";
    }

    // Devuelve la vista con el listado de pruebas médicas
    @GetMapping("/listPrueba")
    public String listPruebaView(Model model) {
        model.addAttribute("pruebas", pruebaService.getAllPruebas());
        model.addAttribute("pacientes", pacienteService.getAllPacientes());
        model.addAttribute("prueba", new Prueba());
        return "listPrueba";
    }

    // Devuelve el formulario para editar o validar una prueba médica
    @GetMapping("/editPrueba/{id}")
    public String editPruebaView(@PathVariable("id") Long id, Model model) {
        model.addAttribute("prueba", pruebaService.getPrueba(id));
        model.addAttribute("pacientes", pacienteService.getAllPacientes());
        return "updatePrueba";
    }
}