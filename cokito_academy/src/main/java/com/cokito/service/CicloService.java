package com.cokito.service;

import com.cokito.model.Ciclo;
import com.cokito.repository.CicloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CicloService {

    @Autowired
    private CicloRepository cicloRepository;

    public List<Ciclo> getAllCiclos() {
        return cicloRepository.findAll();
    }

    public Ciclo addCiclo(Ciclo ciclo) {
        return cicloRepository.save(ciclo);
    }
}
