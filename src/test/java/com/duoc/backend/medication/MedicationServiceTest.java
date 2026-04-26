package com.duoc.backend.medication;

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

class MedicationServiceTest {

    @Mock
    private MedicationRepository medicationRepository;

    @InjectMocks
    private MedicationService medicationService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldReturnAllMedications() {
        Medication medication = new Medication();
        medication.setId(1L);
        when(medicationRepository.findAll()).thenReturn(List.of(medication));

        List<Medication> result = medicationService.getAllMedications();

        assertEquals(1, result.size());
        verify(medicationRepository, times(1)).findAll();
    }

    @Test
    void shouldReturnMedicationById() {
        Medication medication = new Medication();
        medication.setId(2L);
        when(medicationRepository.findById(2L)).thenReturn(Optional.of(medication));

        Medication result = medicationService.getMedicationById(2L);

        assertEquals(2L, result.getId());
        verify(medicationRepository, times(1)).findById(2L);
    }

    @Test
    void shouldReturnNullWhenMedicationNotFound() {
        when(medicationRepository.findById(40L)).thenReturn(Optional.empty());

        Medication result = medicationService.getMedicationById(40L);

        assertNull(result);
        verify(medicationRepository, times(1)).findById(40L);
    }

    @Test
    void shouldSaveMedication() {
        Medication medication = new Medication();
        medication.setName("Antibiotico");
        when(medicationRepository.save(medication)).thenReturn(medication);

        Medication result = medicationService.saveMedication(medication);

        assertEquals("Antibiotico", result.getName());
        verify(medicationRepository, times(1)).save(medication);
    }

    @Test
    void shouldDeleteMedication() {
        medicationService.deleteMedication(9L);

        verify(medicationRepository, times(1)).deleteById(9L);
    }
}
