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

class CareServiceTest {

    @Mock
    private CareRepository careRepository;

    @InjectMocks
    private CareService careService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldReturnAllCares() {
        Care care = new Care();
        care.setId(1L);
        when(careRepository.findAll()).thenReturn(List.of(care));

        List<Care> result = careService.getAllCares();

        assertEquals(1, result.size());
        verify(careRepository, times(1)).findAll();
    }

    @Test
    void shouldReturnCareById() {
        Care care = new Care();
        care.setId(1L);
        when(careRepository.findById(1L)).thenReturn(Optional.of(care));

        Care result = careService.getCareById(1L);

        assertEquals(1L, result.getId());
        verify(careRepository, times(1)).findById(1L);
    }

    @Test
    void shouldReturnNullWhenCareNotFound() {
        when(careRepository.findById(123L)).thenReturn(Optional.empty());

        Care result = careService.getCareById(123L);

        assertNull(result);
        verify(careRepository, times(1)).findById(123L);
    }

    @Test
    void shouldSaveCare() {
        Care care = new Care();
        care.setName("Vacunacion");
        when(careRepository.save(care)).thenReturn(care);

        Care result = careService.saveCare(care);

        assertEquals("Vacunacion", result.getName());
        verify(careRepository, times(1)).save(care);
    }

    @Test
    void shouldDeleteCare() {
        careService.deleteCare(7L);

        verify(careRepository, times(1)).deleteById(7L);
    }
}
