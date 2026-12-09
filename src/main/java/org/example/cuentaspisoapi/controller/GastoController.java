package org.example.cuentaspisoapi.controller;

import org.example.cuentaspisoapi.model.Gasto;
import org.example.cuentaspisoapi.repository.GastoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/gastos")
public class GastoController {

    private final GastoRepository repo;

    public GastoController(GastoRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public ResponseEntity<Gasto> crear(@RequestBody Gasto gasto) {
        Gasto guardado = repo.save(gasto);
        return ResponseEntity.status(HttpStatus.CREATED).body(guardado);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Gasto> obtener(@PathVariable Integer id) {
        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}