package com.duoc.backend.medication;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class MedicationControllerTest {

    @Mock
    private MedicationService medicationService;

    @InjectMocks
    private MedicationController medicationController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldGetAllMedications() {
        Medication medication = new Medication();
        medication.setId(1L);
        when(medicationService.getAllMedications()).thenReturn(List.of(medication));

        List<Medication> result = medicationController.getAllMedications();

        assertEquals(1, result.size());
        verify(medicationService, times(1)).getAllMedications();
    }

    @Test
    void shouldGetMedicationById() {
        Medication medication = new Medication();
        medication.setId(5L);
        when(medicationService.getMedicationById(5L)).thenReturn(medication);

        Medication result = medicationController.getMedicationById(5L);

        assertEquals(5L, result.getId());
        verify(medicationService, times(1)).getMedicationById(5L);
    }

    @Test
    void shouldSaveMedication() {
        Medication medication = new Medication();
        medication.setName("Analgésico");
        when(medicationService.saveMedication(medication)).thenReturn(medication);

        Medication result = medicationController.saveMedication(medication);

        assertEquals("Analgésico", result.getName());
        verify(medicationService, times(1)).saveMedication(medication);
    }

    @Test
    void shouldDeleteMedication() {
        medicationController.deleteMedication(2L);

        verify(medicationService, times(1)).deleteMedication(2L);
    }
}
