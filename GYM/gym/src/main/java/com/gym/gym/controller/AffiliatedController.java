package com.gym.gym.controller;

import com.gym.gym.model.AffiliatedModel;
import com.gym.gym.service.AffiliatedService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/affiliated") // prefijo para todas las rutas
public class AffiliatedController {

    @Autowired
    private AffiliatedService service;

    // Crear un afiliado
    // POST http://localhost:8080/api/affiliated/create
    @PostMapping("/create")
    public AffiliatedModel create(@RequestBody AffiliatedModel affiliated) {
        return service.save(affiliated);
    }

    // Obtener todos los afiliados
    // GET http://localhost:8080/api/affiliated
    @GetMapping
    public List<AffiliatedModel> getAll() {
        return service.getAll();
    }

}