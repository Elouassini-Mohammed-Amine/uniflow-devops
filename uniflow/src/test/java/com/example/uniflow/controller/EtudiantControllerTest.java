package com.example.uniflow.controller;

import com.example.uniflow.model.Etudiant;
import com.example.uniflow.repository.EtudiantRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EtudiantControllerTest {

    @Mock
    private EtudiantRepository repository;

    @InjectMocks
    private EtudiantController controller;

    @Test
    void getAll_shouldReturnAllEtudiants() {
        Etudiant e1 = new Etudiant();
        e1.setNom("Elouassini");
        Etudiant e2 = new Etudiant();
        e2.setNom("Benali");

        when(repository.findAll()).thenReturn(List.of(e1, e2));

        List<Etudiant> result = controller.getAll();

        assertEquals(2, result.size());
        assertEquals("Elouassini", result.get(0).getNom());
        verify(repository, times(1)).findAll();
    }

    @Test
    void create_shouldSaveAndReturnEtudiant() {
        Etudiant etudiant = new Etudiant();
        etudiant.setNom("Alami");
        etudiant.setPrenom("Sara");
        etudiant.setEmail("sara.alami@usmba.ac.ma");

        when(repository.save(etudiant)).thenReturn(etudiant);

        Etudiant result = controller.create(etudiant);

        assertNotNull(result);
        assertEquals("Alami", result.getNom());
        assertEquals("sara.alami@usmba.ac.ma", result.getEmail());
        verify(repository, times(1)).save(etudiant);
    }

    @Test
    void update_whenExists_shouldUpdateAndReturnEtudiant() {
        Etudiant existing = new Etudiant();
        existing.setNom("Ancien Nom");
        existing.setPrenom("Ancien Prenom");
        existing.setEmail("ancien@usmba.ac.ma");

        Etudiant details = new Etudiant();
        details.setNom("Nouveau Nom");
        details.setPrenom("Nouveau Prenom");
        details.setEmail("nouveau@usmba.ac.ma");

        when(repository.findById(1L)).thenReturn(Optional.of(existing));
        when(repository.save(any(Etudiant.class))).thenAnswer(inv -> inv.getArgument(0));

        Etudiant result = controller.update(1L, details);

        assertEquals("Nouveau Nom", result.getNom());
        assertEquals("Nouveau Prenom", result.getPrenom());
        assertEquals("nouveau@usmba.ac.ma", result.getEmail());
        verify(repository, times(1)).save(existing);
    }

    @Test
    void update_whenNotFound_shouldThrowException() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> controller.update(99L, new Etudiant()));

        assertTrue(ex.getMessage().contains("99"));
        verify(repository, never()).save(any());
    }

    @Test
    void delete_shouldCallDeleteById() {
        doNothing().when(repository).deleteById(1L);

        controller.delete(1L);

        verify(repository, times(1)).deleteById(1L);
    }
}