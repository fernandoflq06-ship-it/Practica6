package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.model.Paciente;
import com.example.demo.model.PacienteService;

@Controller
public class PacienteViewController {

    @Autowired
    private PacienteService pacienteService;

    // Devuelve la página principal (index.html)
    @GetMapping("/")
    public String indexView() {
        return "index";
    }

    // Devuelve el formulario para añadir un nuevo paciente (RF1)
    @GetMapping("/addPaciente")
    public String addPacienteView(Model model) {
        model.addAttribute("paciente", new Paciente());
        return "addPaciente";
    }

    // Devuelve la vista con el listado de pacientes
    @GetMapping("/listPaciente")
    public String listPacienteView(Model model) {
        model.addAttribute("pacientes", pacienteService.getAllPacientes());
        return "listPaciente";
    }
    // Devuelve el formulario para editar un paciente existente
    @GetMapping("/editPaciente/{id}")
    public String editPacienteView(@PathVariable("id") Long id, Model model) {
        model.addAttribute("paciente", pacienteService.getPaciente(id));
        return "updatePaciente";
    }
}