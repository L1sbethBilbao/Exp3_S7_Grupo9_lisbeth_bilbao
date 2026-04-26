package com.duoc.backend.care;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class CareControllerTest {

    @Mock
    private CareRepository careRepository;

    @InjectMocks
    private CareController careController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldGetAllCares() {
        Care care = new Care();
        care.setId(1L);
        when(careRepository.findAll()).thenReturn(List.of(care));

        List<Care> result = careController.getAllCares();

        assertEquals(1, result.size());
        verify(careRepository, times(1)).findAll();
    }

    @Test
    void shouldGetCareById() {
        Care care = new Care();
        care.setId(8L);
        when(careRepository.findById(8L)).thenReturn(Optional.of(care));

        Care result = careController.getCareById(8L);

        assertEquals(8L, result.getId());
        verify(careRepository, times(1)).findById(8L);
    }

    @Test
    void shouldReturnNullWhenCareByIdNotFound() {
        when(careRepository.findById(50L)).thenReturn(Optional.empty());

        Care result = careController.getCareById(50L);

        assertNull(result);
    }

    @Test
    void shouldSaveCare() {
        Care care = new Care();
        care.setName("Peluqueria");
        when(careRepository.save(care)).thenReturn(care);

        Care result = careController.saveCare(care);

        assertEquals("Peluqueria", result.getName());
        verify(careRepository, times(1)).save(care);
    }

    @Test
    void shouldDeleteCare() {
        careController.deleteCare(12L);

        verify(careRepository, times(1)).deleteById(12L);
    }
}
