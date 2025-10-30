package com.cokito.controller;

import com.cokito.model.ProgresoSesion;
import com.cokito.service.ProgresoSesionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/progresosesion")
public class ProgresoSesionController {

    @Autowired
    private ProgresoSesionService progresoSesionService;

    @GetMapping
    public List<ProgresoSesion> getProgresos() {
        return progresoSesionService.getAllProgresos();
    }

    @PostMapping
    public ProgresoSesion addProgreso(@RequestBody ProgresoSesion progresoSesion) {
        return progresoSesionService.addProgreso(progresoSesion);
    }
}
