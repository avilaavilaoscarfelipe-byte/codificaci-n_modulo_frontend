package com.example.Tienda_ropa.controller;

import com.example.Tienda_ropa.model.Prenda;
import com.example.Tienda_ropa.repository.PrendaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;



@RestController
@RequestMapping("/api/prendas")
public class PrendaController {

    @Autowired
    private PrendaRepository prendaRepository;

    @PostMapping("/guardar")
    public Prenda guardarPrenda(@RequestBody Prenda prenda) {
        return prendaRepository.save(prenda);
    }

    @GetMapping("/listar")
    public List<Prenda> listarPrendas() {
        return prendaRepository.findAll();
    }
}
