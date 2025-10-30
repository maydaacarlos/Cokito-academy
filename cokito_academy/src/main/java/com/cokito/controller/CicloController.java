package com.cokito.controller;

import com.cokito.model.Ciclo;
import com.cokito.service.CicloService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ciclo")
public class CicloController {

    @Autowired
    private CicloService cicloService;

    @GetMapping
    public List<Ciclo> getCiclos() {
        return cicloService.getAllCiclos();
    }

    @PostMapping
    public Ciclo addCiclo(@RequestBody Ciclo ciclo) {
        return cicloService.addCiclo(ciclo);
    }
}
