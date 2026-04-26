package com.duoc.backend;

import com.duoc.backend.Invoice.Invoice;
import com.duoc.backend.appointment.Appointment;
import com.duoc.backend.care.Care;
import com.duoc.backend.medication.Medication;
import com.duoc.backend.patient.Patient;
import com.duoc.backend.user.User;
import org.junit.jupiter.api.Test;

import java.security.Key;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ModelAndUtilityTest {

    @Test
    void shouldReadAndWritePatientFields() {
        Patient patient = new Patient();
        patient.setId(1L);
        patient.setName("Firulais");
        patient.setSpecies("Perro");
        patient.setBreed("Labrador");
        patient.setAge(5);
        patient.setOwner("Juan");

        assertEquals(1L, patient.getId());
        assertEquals("Firulais", patient.getName());
        assertEquals("Perro", patient.getSpecies());
        assertEquals("Labrador", patient.getBreed());
        assertEquals(5, patient.getAge());
        assertEquals("Juan", patient.getOwner());
    }

    @Test
    void shouldReadAndWriteAppointmentFields() {
        Appointment appointment = new Appointment();
        appointment.setId(9L);
        appointment.setDate(LocalDate.of(2026, 4, 26));
        appointment.setTime(LocalTime.of(10, 30));
        appointment.setReason("Control");
        appointment.setVeterinarian("Dra. Perez");

        assertEquals(9L, appointment.getId());
        assertEquals(LocalDate.of(2026, 4, 26), appointment.getDate());
        assertEquals(LocalTime.of(10, 30), appointment.getTime());
        assertEquals("Control", appointment.getReason());
        assertEquals("Dra. Perez", appointment.getVeterinarian());
    }

    @Test
    void shouldReadAndWriteCareMedicationAndInvoiceFields() {
        Care care = new Care();
        care.setId(2L);
        care.setName("Vacunacion");
        care.setCost(10000.0);

        Medication medication = new Medication();
        medication.setId(3L);
        medication.setName("Antibiotico");
        medication.setCost(7000.0);

        Invoice invoice = new Invoice();
        invoice.setId(4L);
        invoice.setPatientName("Michi");
        invoice.setDate(LocalDate.of(2026, 4, 26));
        invoice.setTime(LocalTime.of(11, 0));
        invoice.setCares(List.of(care));
        invoice.setMedications(List.of(medication));
        invoice.setTotalCost(17000.0);

        assertEquals(2L, care.getId());
        assertEquals("Vacunacion", care.getName());
        assertEquals(10000.0, care.getCost());
        assertEquals(3L, medication.getId());
        assertEquals("Antibiotico", medication.getName());
        assertEquals(7000.0, medication.getCost());
        assertEquals(4L, invoice.getId());
        assertEquals("Michi", invoice.getPatientName());
        assertEquals(LocalDate.of(2026, 4, 26), invoice.getDate());
        assertEquals(LocalTime.of(11, 0), invoice.getTime());
        assertEquals(1, invoice.getCares().size());
        assertEquals(1, invoice.getMedications().size());
        assertEquals(17000.0, invoice.getTotalCost());
    }

    @Test
    void shouldReadAndWriteUserFieldsAndFlags() {
        User user = new User();
        user.setId(1);
        user.setUsername("prueba");
        user.setEmail("mail@test.com");
        user.setPassword("123456");
        user.setEnabled(true);

        assertEquals(1, user.getId());
        assertEquals("prueba", user.getUsername());
        assertEquals("mail@test.com", user.getEmail());
        assertEquals("123456", user.getPassword());
        assertTrue(user.isEnabled());
        assertNull(user.getAuthorities());
        assertTrue(user.isAccountNonExpired());
        assertTrue(user.isAccountNonLocked());
        assertTrue(user.isCredentialsNonExpired());
    }

    @Test
    void shouldReturnGreetingAndSigningKeys() {
        SecuredController securedController = new SecuredController();
        String greeting = securedController.greetings("Lis");

        Key keyUtf = Constants.getSigningKey(Constants.SUPER_SECRET_KEY);
        Key keyB64 = Constants.getSigningKeyB64(Constants.SUPER_SECRET_KEY);

        assertEquals("Hello {Lis}", greeting);
        assertNotNull(keyUtf);
        assertNotNull(keyB64);
    }
}
