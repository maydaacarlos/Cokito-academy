package com.cokito.controller;

import com.cokito.model.Matricula;
import com.cokito.service.MatriculaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/matricula")
public class MatriculaController {

    @Autowired
    private MatriculaService matriculaService;

    @GetMapping
    public List<Matricula> getMatriculas() {
        return matriculaService.getAllMatriculas();
    }

    @PostMapping
    public Matricula addMatricula(@RequestBody Matricula matricula) {
        return matriculaService.addMatricula(matricula);
    }
}
