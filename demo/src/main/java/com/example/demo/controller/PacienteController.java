package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Paciente;
import com.example.demo.model.PacienteService;

import jakarta.servlet.http.HttpServletResponse;

@RestController
public class PacienteController {

    @Autowired
    private PacienteService pacienteService;

    

    @GetMapping("/paciente")
    public List<Paciente> getAllPacientes() {
        return pacienteService.getAllPacientes();
    }

    @GetMapping("/paciente/{id}")
    public Paciente getPaciente(@PathVariable("id") Long id) {
        return pacienteService.getPaciente(id);
    }

    @PostMapping(value = "/paciente", consumes = "application/json")
    public Paciente addPaciente(@RequestBody Paciente paciente) {
        return pacienteService.addPaciente(paciente);
    }

    @PutMapping(value = "/paciente", consumes = "application/json")
    public void updatePaciente(@RequestBody Paciente paciente) {
        pacienteService.updatePaciente(paciente);
    }

    @DeleteMapping("/paciente/{id}")
    public void deletePaciente(@PathVariable("id") Long id) {
        Paciente p = pacienteService.getPaciente(id);
        if (p != null) {
            pacienteService.removePaciente(p);
        }
    }

    //Métodos para manejar formularios HTML

    @PostMapping(value = "/paciente", consumes = "application/x-www-form-urlencoded")
    public void savePacienteForm(@ModelAttribute("paciente") Paciente paciente, HttpServletResponse response) throws Exception {
        pacienteService.addPaciente(paciente);
        response.sendRedirect("/listPaciente");
    }

    @PostMapping(value = "/paciente/update", consumes = "application/x-www-form-urlencoded")
    public void updatePacienteForm(@ModelAttribute("paciente") Paciente paciente, HttpServletResponse response) throws Exception {
        pacienteService.updatePaciente(paciente);
        response.sendRedirect("/listPaciente");
    }

    @PostMapping("/paciente/delete/{id}")
    public void deletePacienteForm(@PathVariable("id") Long id, HttpServletResponse response) throws Exception {
        Paciente p = pacienteService.getPaciente(id);
        if (p != null) {
            pacienteService.removePaciente(p);
        }
        response.sendRedirect("/listPaciente");
    }

    
}
