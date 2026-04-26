package com.duoc.backend.config;

import com.duoc.backend.Invoice.Invoice;
import com.duoc.backend.Invoice.InvoiceRepository;
import com.duoc.backend.appointment.Appointment;
import com.duoc.backend.appointment.AppointmentRepository;
import com.duoc.backend.care.Care;
import com.duoc.backend.care.CareRepository;
import com.duoc.backend.medication.Medication;
import com.duoc.backend.medication.MedicationRepository;
import com.duoc.backend.patient.Patient;
import com.duoc.backend.patient.PatientRepository;
import com.duoc.backend.user.User;
import com.duoc.backend.user.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class DataInitializerTest {

    private UserRepository userRepository;
    private PatientRepository patientRepository;
    private MedicationRepository medicationRepository;
    private CareRepository careRepository;
    private AppointmentRepository appointmentRepository;
    private InvoiceRepository invoiceRepository;
    private DataInitializer dataInitializer;

    @BeforeEach
    void setUp() {
        userRepository = org.mockito.Mockito.mock(UserRepository.class);
        patientRepository = org.mockito.Mockito.mock(PatientRepository.class);
        medicationRepository = org.mockito.Mockito.mock(MedicationRepository.class);
        careRepository = org.mockito.Mockito.mock(CareRepository.class);
        appointmentRepository = org.mockito.Mockito.mock(AppointmentRepository.class);
        invoiceRepository = org.mockito.Mockito.mock(InvoiceRepository.class);

        dataInitializer = new DataInitializer(
                userRepository,
                patientRepository,
                medicationRepository,
                careRepository,
                appointmentRepository,
                invoiceRepository
        );
    }

    @Test
    void shouldSeedUsersAndBusinessDataWhenTablesAreEmpty() throws Exception {
        when(userRepository.count()).thenReturn(0L);
        when(patientRepository.count()).thenReturn(0L);

        when(patientRepository.save(any(Patient.class))).thenAnswer(invocation -> {
            Patient p = invocation.getArgument(0);
            if (p.getId() == null) {
                p.setId(1L);
            }
            return p;
        });
        when(medicationRepository.save(any(Medication.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(careRepository.save(any(Care.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(appointmentRepository.save(any(Appointment.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(invoiceRepository.save(any(Invoice.class))).thenAnswer(invocation -> invocation.getArgument(0));

        dataInitializer.run(null);

        verify(userRepository, times(3)).save(any(User.class));
        verify(patientRepository, times(2)).save(any(Patient.class));
        verify(medicationRepository, times(2)).save(any(Medication.class));
        verify(careRepository, times(2)).save(any(Care.class));
        verify(appointmentRepository, times(2)).save(any(Appointment.class));
        verify(invoiceRepository, times(2)).save(any(Invoice.class));
    }

    @Test
    void shouldNotSeedBusinessDataWhenPatientsAlreadyExist() throws Exception {
        when(userRepository.count()).thenReturn(0L);
        when(patientRepository.count()).thenReturn(5L);

        dataInitializer.run(null);

        verify(userRepository, times(3)).save(any(User.class));
        verify(patientRepository, never()).save(any(Patient.class));
        verify(medicationRepository, never()).save(any(Medication.class));
        verify(careRepository, never()).save(any(Care.class));
        verify(appointmentRepository, never()).save(any(Appointment.class));
        verify(invoiceRepository, never()).save(any(Invoice.class));
    }

    @Test
    void shouldSkipUserSeedingWhenUsersAlreadyExist() throws Exception {
        when(userRepository.count()).thenReturn(2L);
        when(patientRepository.count()).thenReturn(10L);

        dataInitializer.run(null);

        verify(userRepository, never()).save(any(User.class));
        verify(patientRepository, never()).save(any(Patient.class));
    }

    @Test
    void shouldCreateEnabledUsersWithExpectedData() throws Exception {
        when(userRepository.count()).thenReturn(0L);
        when(patientRepository.count()).thenReturn(1L);

        dataInitializer.run(null);

        ArgumentCaptor<User> userCaptor = ArgumentCaptor.forClass(User.class);
        verify(userRepository, times(3)).save(userCaptor.capture());

        User firstUser = userCaptor.getAllValues().get(0);
        assertEquals("prueba", firstUser.getUsername());
        assertEquals("prueba@gmail.com", firstUser.getEmail());
        assertEquals("123456", firstUser.getPassword());
        assertEquals(true, firstUser.isEnabled());
    }
}
