package com.cokito.service;

import com.cokito.model.ProgresoSesion;
import com.cokito.repository.ProgresoSesionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProgresoSesionService {

    @Autowired
    private ProgresoSesionRepository progresoSesionRepository;

    public List<ProgresoSesion> getAllProgresos() {
        return progresoSesionRepository.findAll();
    }

    public ProgresoSesion addProgreso(ProgresoSesion progresoSesion) {
        return progresoSesionRepository.save(progresoSesion);
    }
}
