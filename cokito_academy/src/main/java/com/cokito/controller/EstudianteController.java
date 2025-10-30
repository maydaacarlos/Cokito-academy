package com.cokito.controller;

import com.cokito.model.Estudiante;
import com.cokito.service.EstudianteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/estudiante")
public class EstudianteController {

    @Autowired
    private EstudianteService estudianteService;

    @GetMapping
    public List<Estudiante> getEstudiantes() {
        return estudianteService.getAllEstudiantes();
    }

    @PostMapping
    public Estudiante addEstudiante(@RequestBody Estudiante estudiante) {
        return estudianteService.addEstudiante(estudiante);
    }
}
