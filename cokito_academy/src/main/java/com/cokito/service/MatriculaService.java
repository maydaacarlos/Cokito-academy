package com.cokito.service;

import com.cokito.model.Matricula;
import com.cokito.repository.MatriculaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MatriculaService {

    @Autowired
    private MatriculaRepository matriculaRepository;

    public List<Matricula> getAllMatriculas() {
        return matriculaRepository.findAll();
    }

    public Matricula addMatricula(Matricula matricula) {
        return matriculaRepository.save(matricula);
    }
}
