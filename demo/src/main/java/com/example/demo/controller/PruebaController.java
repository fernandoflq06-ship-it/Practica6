package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Paciente;
import com.example.demo.model.PacienteService;
import com.example.demo.model.Prueba;
import com.example.demo.model.PruebaService;

import jakarta.servlet.http.HttpServletResponse;

@RestController
public class PruebaController {

    @Autowired
    private PruebaService pruebaService;

    @Autowired
    private PacienteService pacienteService;

    // Devuelve todas las pruebas propuestas
    @GetMapping("/pruebas")
    public List<Prueba> getPruebas() {
        return pruebaService.getAllPruebas();
    }

    // Devuelve una prueba por ID
    @GetMapping("/prueba/{id}")
    public Prueba getPrueba(@PathVariable("id") Long id) {
        return pruebaService.getPrueba(id);
    }

    // Añade una prueba propuesta en formato JSON (Para Postman)
    @PostMapping(value = "/prueba", consumes = {MediaType.APPLICATION_JSON_VALUE})
    public ResponseEntity<?> savePrueba(@RequestBody Prueba prueba) {
        try {
            pruebaService.addPrueba(prueba);
            return ResponseEntity.ok().body("Una nueva prueba se ha añadido al protocolo");
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("La prueba ya existe o ha ocurrido un error");
        }
    }

    // Añade una prueba propuesta desde el formulario HTML y redirige al listado
    @PostMapping(value = "/prueba", consumes = {MediaType.APPLICATION_FORM_URLENCODED_VALUE})
    public void saveHTML(@ModelAttribute("prueba") Prueba prueba,
                         @RequestParam("pacienteId") Long pacienteId,
                         HttpServletResponse response) throws Exception {
        Paciente pac = pacienteService.getPaciente(pacienteId);
        prueba.setPaciente(pac);
        prueba.setValidada(false);
        pruebaService.addPrueba(prueba);
        response.sendRedirect("/listPrueba");
    }

    // Modifica una prueba desde el formulario desplegable de listPrueba.html
    @PostMapping(value = "/prueba/update", consumes = {MediaType.APPLICATION_FORM_URLENCODED_VALUE})
    public void updatePruebaForm(@ModelAttribute("prueba") Prueba prueba,
                                 @RequestParam("pacienteId") Long pacienteId,
                                 HttpServletResponse response) throws Exception {
        Paciente pac = pacienteService.getPaciente(pacienteId);
        prueba.setPaciente(pac);
        pruebaService.updatePrueba(prueba);
        response.sendRedirect("/listPrueba");
    }

    // Valida una prueba desde el botón de listPrueba.html
    @PostMapping("/prueba/validar/{id}")
    public void validarPruebaForm(@PathVariable("id") Long id, HttpServletResponse response) throws Exception {
        Prueba p = pruebaService.getPrueba(id);
        if (p != null) {
            p.setValidada(true);
            pruebaService.updatePrueba(p);
        }
        response.sendRedirect("/listPrueba");
    }

    // borra una prueba desde el botón de listPrueba.html
    @PostMapping("/prueba/delete/{id}")
    public void deletePruebaForm(@PathVariable("id") Long id, HttpServletResponse response) throws Exception {
        pruebaService.removePruebaID(id);
        response.sendRedirect("/listPrueba");
    }

    // Modifica o valida una prueba propuesta (Postman)
    @PutMapping("/prueba")
    public ResponseEntity<?> updatePrueba(@RequestBody Prueba prueba) {
        try {
            pruebaService.updatePrueba(prueba);
            return ResponseEntity.ok().body("La prueba se ha actualizado/validado correctamente");
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Error al actualizar la prueba");
        }
    }

    // Descarta una prueba pasando el objeto Prueba (Postman)
    @DeleteMapping("/prueba")
    public ResponseEntity<?> deletePrueba(@RequestBody Prueba prueba) {
        try {
            pruebaService.removePrueba(prueba);
            return ResponseEntity.ok().body("La prueba se ha descartado del cribado");
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Error al descartar la prueba");
        }
    }

    // Descarta una prueba por ID (Postman)
    @DeleteMapping("/prueba/{id}")
    public ResponseEntity<?> deletePrueba(@PathVariable("id") Long id) {
        try {
            pruebaService.removePruebaID(id);
            return ResponseEntity.ok().body("La prueba se ha descartado del cribado");
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Error al descartar la prueba");
        }
    }
}
