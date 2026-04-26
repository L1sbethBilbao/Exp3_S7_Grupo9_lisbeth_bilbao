package com.duoc.backend.appointment;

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

class AppointmentServiceTest {

    @Mock
    private AppointmentRepository appointmentRepository;

    @InjectMocks
    private AppointmentService appointmentService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldReturnAllAppointments() {
        Appointment appointment = new Appointment();
        appointment.setId(1L);
        when(appointmentRepository.findAll()).thenReturn(List.of(appointment));

        Iterable<Appointment> result = appointmentService.getAllAppointments();

        assertEquals(1, ((List<Appointment>) result).size());
        verify(appointmentRepository, times(1)).findAll();
    }

    @Test
    void shouldReturnAppointmentWhenIdExists() {
        Appointment appointment = new Appointment();
        appointment.setId(10L);
        when(appointmentRepository.findById(10L)).thenReturn(Optional.of(appointment));

        Appointment result = appointmentService.getAppointmentById(10L);

        assertEquals(10L, result.getId());
        verify(appointmentRepository, times(1)).findById(10L);
    }

    @Test
    void shouldReturnNullWhenIdDoesNotExist() {
        when(appointmentRepository.findById(99L)).thenReturn(Optional.empty());

        Appointment result = appointmentService.getAppointmentById(99L);

        assertNull(result);
        verify(appointmentRepository, times(1)).findById(99L);
    }

    @Test
    void shouldSaveAppointment() {
        Appointment appointment = new Appointment();
        appointment.setReason("Control");
        when(appointmentRepository.save(appointment)).thenReturn(appointment);

        Appointment result = appointmentService.saveAppointment(appointment);

        assertEquals("Control", result.getReason());
        verify(appointmentRepository, times(1)).save(appointment);
    }

    @Test
    void shouldDeleteAppointmentById() {
        appointmentService.deleteAppointment(5L);

        verify(appointmentRepository, times(1)).deleteById(5L);
    }
}
