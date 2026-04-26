package com.duoc.backend.appointment;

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

class AppointmentControllerTest {

    @Mock
    private AppointmentService appointmentService;

    @InjectMocks
    private AppointmentController appointmentController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldGetAllAppointments() {
        Appointment appointment = new Appointment();
        appointment.setId(1L);
        when(appointmentService.getAllAppointments()).thenReturn(List.of(appointment));

        List<Appointment> result = appointmentController.getAllAppointments();

        assertEquals(1, result.size());
        verify(appointmentService, times(1)).getAllAppointments();
    }

    @Test
    void shouldGetAppointmentById() {
        Appointment appointment = new Appointment();
        appointment.setId(4L);
        when(appointmentService.getAppointmentById(4L)).thenReturn(appointment);

        Appointment result = appointmentController.getAppointmentById(4L);

        assertEquals(4L, result.getId());
        verify(appointmentService, times(1)).getAppointmentById(4L);
    }

    @Test
    void shouldSaveAppointment() {
        Appointment appointment = new Appointment();
        appointment.setReason("Control");
        when(appointmentService.saveAppointment(appointment)).thenReturn(appointment);

        Appointment result = appointmentController.saveAppointment(appointment);

        assertEquals("Control", result.getReason());
        verify(appointmentService, times(1)).saveAppointment(appointment);
    }

    @Test
    void shouldDeleteAppointment() {
        appointmentController.deleteAppointment(3L);

        verify(appointmentService, times(1)).deleteAppointment(3L);
    }
}
