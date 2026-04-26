package com.duoc.backend.patient;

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

class PatientServiceTest {

    @Mock
    private PatientRepository patientRepository;

    @InjectMocks
    private PatientService patientService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldReturnAllPatients() {
        Patient patient = new Patient();
        patient.setId(1L);
        when(patientRepository.findAll()).thenReturn(List.of(patient));

        Iterable<Patient> result = patientService.getAllPatients();

        assertEquals(1, ((List<Patient>) result).size());
        verify(patientRepository, times(1)).findAll();
    }

    @Test
    void shouldReturnPatientById() {
        Patient patient = new Patient();
        patient.setId(2L);
        when(patientRepository.findById(2L)).thenReturn(Optional.of(patient));

        Patient result = patientService.getPatientById(2L);

        assertEquals(2L, result.getId());
    }

    @Test
    void shouldReturnNullWhenPatientDoesNotExist() {
        when(patientRepository.findById(200L)).thenReturn(Optional.empty());

        Patient result = patientService.getPatientById(200L);

        assertNull(result);
    }

    @Test
    void shouldSavePatient() {
        Patient patient = new Patient();
        patient.setName("Firulais");
        when(patientRepository.save(patient)).thenReturn(patient);

        Patient result = patientService.savePatient(patient);

        assertEquals("Firulais", result.getName());
    }

    @Test
    void shouldDeletePatient() {
        patientService.deletePatient(7L);

        verify(patientRepository, times(1)).deleteById(7L);
    }
}
