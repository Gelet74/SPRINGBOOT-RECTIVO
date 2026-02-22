package com.example.demo.controller;

import com.example.demo.model.Articulo;
import com.example.demo.repository.ArticuloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/articulo")
public class ArticuloController {

    @Autowired
    private ArticuloRepository articuloRepository;

    @GetMapping
    public List<Articulo> getArticulos() {
        return articuloRepository.findAll();
    }

    @PostMapping
    public Articulo crear(@RequestBody Articulo articulo) {
        return articuloRepository.save(articulo);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable int id) {
        articuloRepository.deleteById(id);
    }

    @PutMapping("/{id}")
    public Articulo actualizar(@PathVariable int id, @RequestBody Articulo articulo) {
        return articuloRepository.save(articulo);
    }
}