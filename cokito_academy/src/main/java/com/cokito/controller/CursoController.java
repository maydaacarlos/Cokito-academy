package com.cokito.controller;

import com.cokito.model.Curso;
import com.cokito.service.CursoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/curso")
public class CursoController {

    @Autowired
    private CursoService cursoService;

    @GetMapping
    public List<Curso> getCursos() {
        return cursoService.getAllCursos();
    }

    @PostMapping
    public Curso addCurso(@RequestBody Curso curso) {
        return cursoService.addCurso(curso);
    }
}
