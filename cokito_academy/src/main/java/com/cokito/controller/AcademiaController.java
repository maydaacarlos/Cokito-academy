package com.cokito.controller;

import com.cokito.model.Academia;
import com.cokito.service.AcademiaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/academia")
public class AcademiaController {

    @Autowired
    private AcademiaService academiaService;

    @GetMapping
    public List<Academia> getAcademias() {
        return academiaService.getAllAcademias();
    }

    @PostMapping
    public Academia addAcademia(@RequestBody Academia academia) {
        return academiaService.addAcademia(academia);
    }
}
