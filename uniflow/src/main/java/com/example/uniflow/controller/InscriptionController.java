package com.example.uniflow.controller;

import com.example.uniflow.model.Inscription;
import com.example.uniflow.repository.InscriptionRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inscriptions")
public class InscriptionController {

    private final InscriptionRepository repository;

    public InscriptionController(InscriptionRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Inscription> getAll() {
        return repository.findAll();
    }

    @PostMapping
    public Inscription create(@RequestBody Inscription inscription) {
        return repository.save(inscription);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repository.deleteById(id);
    }
}