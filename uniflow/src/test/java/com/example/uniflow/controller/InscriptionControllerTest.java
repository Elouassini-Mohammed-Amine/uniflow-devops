package com.example.uniflow.controller;

import com.example.uniflow.model.Inscription;
import com.example.uniflow.repository.InscriptionRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class InscriptionControllerTest {

    @Mock
    private InscriptionRepository repository;

    @InjectMocks
    private InscriptionController controller;

    @Test
    void getAll_shouldReturnAllInscriptions() {
        Inscription i1 = new Inscription();
        Inscription i2 = new Inscription();

        when(repository.findAll()).thenReturn(List.of(i1, i2));

        List<Inscription> result = controller.getAll();

        assertEquals(2, result.size());
        verify(repository, times(1)).findAll();
    }

    @Test
    void create_shouldSaveAndReturnInscription() {
        Inscription inscription = new Inscription();

        when(repository.save(inscription)).thenReturn(inscription);

        Inscription result = controller.create(inscription);

        assertNotNull(result);
        verify(repository, times(1)).save(inscription);
    }

    @Test
    void delete_shouldCallDeleteById() {
        doNothing().when(repository).deleteById(1L);

        controller.delete(1L);

        verify(repository, times(1)).deleteById(1L);
    }
}