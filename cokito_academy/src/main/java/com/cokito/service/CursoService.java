package com.cokito.service;

import com.cokito.model.Curso;
import com.cokito.repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CursoService {

    @Autowired
    private CursoRepository cursoRepository;

    public List<Curso> getAllCursos() {
        return cursoRepository.findAll();
    }

    public Curso addCurso(Curso curso) {
        return cursoRepository.save(curso);
    }
}
