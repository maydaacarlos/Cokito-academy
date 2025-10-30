package com.cokito.service;

import com.cokito.model.Academia;
import com.cokito.repository.AcademiaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AcademiaService {

    @Autowired
    private AcademiaRepository academiaRepository;

    public List<Academia> getAllAcademias() {
        return academiaRepository.findAll();
    }

    public Academia addAcademia(Academia academia) {
        return academiaRepository.save(academia);
    }
}
