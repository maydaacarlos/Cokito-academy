package com.cokito.service;

import com.cokito.model.Estudiante;
import com.cokito.repository.EstudianteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EstudianteService {

    @Autowired
    private EstudianteRepository estudianteRepository;

    public List<Estudiante> getAllEstudiantes() {
        return estudianteRepository.findAll();
    }

    public Estudiante addEstudiante(Estudiante estudiante) {
        return estudianteRepository.save(estudiante);
    }
}
