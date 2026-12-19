package com.example.uniflow.controller;

import com.example.uniflow.model.Etudiant;
import com.example.uniflow.repository.EtudiantRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/etudiants")
public class EtudiantController {

    private final EtudiantRepository repository;

    public EtudiantController(EtudiantRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Etudiant> getAll() {
        return repository.findAll();
    }

    @PostMapping
    public Etudiant create(@RequestBody Etudiant etudiant) {
        return repository.save(etudiant);
    }

    @PutMapping("/{id}")
    public Etudiant update(@PathVariable Long id, @RequestBody Etudiant details) {
        return repository.findById(id).map(e -> {
            e.setNom(details.getNom());
            e.setPrenom(details.getPrenom());
            e.setEmail(details.getEmail());
            return repository.save(e);
        }).orElseThrow(() -> new RuntimeException("Etudiant introuvable : " + id));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repository.deleteById(id);
    }
}