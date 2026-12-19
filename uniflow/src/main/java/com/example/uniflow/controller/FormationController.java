package com.example.uniflow.controller;

import com.example.uniflow.model.Formation;
import com.example.uniflow.repository.FormationRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/formations")
public class FormationController {

    private final FormationRepository repository;

    public FormationController(FormationRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Formation> getAll() {
        return repository.findAll();
    }

    @PostMapping
    public Formation create(@RequestBody Formation formation) {
        return repository.save(formation);
    }

    @PutMapping("/{id}")
    public Formation update(@PathVariable Long id, @RequestBody Formation details) {
        return repository.findById(id).map(f -> {
            f.setTitre(details.getTitre());
            f.setDescription(details.getDescription());
            f.setDureeHeures(details.getDureeHeures());
            return repository.save(f);
        }).orElseThrow(() -> new RuntimeException("Formation introuvable : " + id));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repository.deleteById(id);
    }
}