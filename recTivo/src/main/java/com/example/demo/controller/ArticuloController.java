package com.example.demo.controller;

import com.example.demo.model.Articulo;
import com.example.demo.repository.ArticuloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/articulos")
public class ArticuloController {

    private static final double MARGEN = 0.30;

    @Autowired
    private ArticuloRepository articuloRepository;

    private Map<String, Object> toResponse(Articulo a) {
        double pvp;
        if (a.getPrecioCompra() != null && a.getPrecioCompra().compareTo(BigDecimal.ZERO) > 0) {
            pvp = a.getPrecioCompra()
                    .multiply(BigDecimal.valueOf(1 + MARGEN))
                    .setScale(2, RoundingMode.HALF_UP)
                    .doubleValue();
        } else {
            pvp = a.getPvp() != null ? a.getPvp() : 0.0;
        }

        Map<String, Object> map = new LinkedHashMap<>();
        map.put("id", a.getId());
        map.put("codigo", a.getCodigo());
        map.put("descripcion", a.getDescripcion());
        map.put("descripcion2", a.getDescripcion2());
        map.put("stock", a.getStock());
        map.put("pvp", pvp);
        return map;
    }

    @GetMapping
    public List<Map<String, Object>> getArticulos() {
        return articuloRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @GetMapping("/codigo/{codigo}")
    public ResponseEntity<Map<String, Object>> getByCodigo(@PathVariable String codigo) {
        return articuloRepository.findByCodigo(codigo)
                .map(this::toResponse)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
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