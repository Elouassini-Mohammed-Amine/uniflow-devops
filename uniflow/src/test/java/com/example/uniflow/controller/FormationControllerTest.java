package com.example.uniflow.controller;

import com.example.uniflow.model.Formation;
import com.example.uniflow.repository.FormationRepository;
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
class FormationControllerTest {

    @Mock
    private FormationRepository repository;

    @InjectMocks
    private FormationController controller;

    @Test
    void getAll_shouldReturnAllFormations() {
        Formation f1 = new Formation();
        f1.setTitre("DevOps");
        Formation f2 = new Formation();
        f2.setTitre("Kubernetes");

        when(repository.findAll()).thenReturn(List.of(f1, f2));

        List<Formation> result = controller.getAll();

        assertEquals(2, result.size());
        assertEquals("DevOps", result.get(0).getTitre());
        verify(repository, times(1)).findAll();
    }

    @Test
    void create_shouldSaveAndReturnFormation() {
        Formation formation = new Formation();
        formation.setTitre("Spring Boot");
        formation.setDescription("API REST");
        formation.setDureeHeures(30);

        when(repository.save(formation)).thenReturn(formation);

        Formation result = controller.create(formation);

        assertNotNull(result);
        assertEquals("Spring Boot", result.getTitre());
        assertEquals(30, result.getDureeHeures());
        verify(repository, times(1)).save(formation);
    }

    @Test
    void update_whenExists_shouldUpdateAndReturnFormation() {
        Formation existing = new Formation();
        existing.setTitre("Ancien Titre");
        existing.setDescription("Ancienne Desc");
        existing.setDureeHeures(10);

        Formation details = new Formation();
        details.setTitre("Nouveau Titre");
        details.setDescription("Nouvelle Desc");
        details.setDureeHeures(20);

        when(repository.findById(1L)).thenReturn(Optional.of(existing));
        when(repository.save(any(Formation.class))).thenAnswer(inv -> inv.getArgument(0));

        Formation result = controller.update(1L, details);

        assertEquals("Nouveau Titre", result.getTitre());
        assertEquals("Nouvelle Desc", result.getDescription());
        assertEquals(20, result.getDureeHeures());
        verify(repository, times(1)).save(existing);
    }

    @Test
    void update_whenNotFound_shouldThrowException() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> controller.update(99L, new Formation()));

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