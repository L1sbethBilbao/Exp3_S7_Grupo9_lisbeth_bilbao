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
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Carga datos de demostración al arranque.
 * <ul>
 *   <li>Usuarios (mín. 3): solo si la tabla de usuarios está vacía.</li>
 *   <li>Pacientes, medicación, cuidados, citas y facturas: solo si no hay pacientes
 *       (evita duplicar al reiniciar; borra la BD o la tabla de pacientes para volver a sembrar).</li>
 * </ul>
 * APIs a probar (todas requieren JWT salvo /login y /greetings):
 * /patient, /medication, /care, /appointment, /invoice, /greetings
 */
@Component
public class DataInitializer implements ApplicationRunner {

    private final UserRepository userRepository;
    private final PatientRepository patientRepository;
    private final MedicationRepository medicationRepository;
    private final CareRepository careRepository;
    private final AppointmentRepository appointmentRepository;
    private final InvoiceRepository invoiceRepository;

    public DataInitializer(
            UserRepository userRepository,
            PatientRepository patientRepository,
            MedicationRepository medicationRepository,
            CareRepository careRepository,
            AppointmentRepository appointmentRepository,
            InvoiceRepository invoiceRepository) {
        this.userRepository = userRepository;
        this.patientRepository = patientRepository;
        this.medicationRepository = medicationRepository;
        this.careRepository = careRepository;
        this.appointmentRepository = appointmentRepository;
        this.invoiceRepository = invoiceRepository;
    }

    @Override
    public void run(ApplicationArguments args) {
        seedUsersIfEmpty();
        if (patientRepository.count() > 0) {
            return;
        }
        seedBusinessDemo();
    }

    private void seedUsersIfEmpty() {
        if (userRepository.count() > 0) {
            return;
        }
        userRepository.save(user("prueba", "prueba@gmail.com", "123456"));
        userRepository.save(user("vetadmin", "admin@veterinaria.cl", "admin123"));
        userRepository.save(user("auxiliar", "auxiliar@veterinaria.cl", "aux123"));
    }

    private void seedBusinessDemo() {
        Patient p1 = new Patient();
        p1.setName("Firulais");
        p1.setSpecies("Perro");
        p1.setBreed("Labrador");
        p1.setAge(5);
        p1.setOwner("Juan Pérez");
        p1 = patientRepository.save(p1);

        Patient p2 = new Patient();
        p2.setName("Michi");
        p2.setSpecies("Gato");
        p2.setBreed("Siamés");
        p2.setAge(3);
        p2.setOwner("Ana Gómez");
        patientRepository.save(p2);

        Medication m1 = medicationRepository.save(med("Antiparasitario spot", 15000.0));
        Medication m2 = medicationRepository.save(med("Antibiótico suspensión", 22000.0));

        Care c1 = careRepository.save(care("Consulta general", 18000.0));
        Care c2 = careRepository.save(care("Vacunación anual", 12000.0));

        Appointment a1 = new Appointment();
        a1.setDate(LocalDate.now().plusDays(2));
        a1.setTime(LocalTime.of(10, 0));
        a1.setReason("Control anual y vacuna");
        a1.setVeterinarian("Dra. López");
        appointmentRepository.save(a1);

        Appointment a2 = new Appointment();
        a2.setDate(LocalDate.now().plusDays(5));
        a2.setTime(LocalTime.of(15, 30));
        a2.setReason("Corte de uñas y revisión");
        a2.setVeterinarian("Dr. Soto");
        appointmentRepository.save(a2);

        Invoice inv1 = new Invoice();
        inv1.setPatientName(p1.getName());
        inv1.setDate(LocalDate.now().minusDays(1));
        inv1.setTime(LocalTime.of(11, 0));
        List<Care> inv1Cares = new ArrayList<>();
        inv1Cares.add(c1);
        inv1.setCares(inv1Cares);
        List<Medication> inv1Meds = new ArrayList<>();
        inv1Meds.add(m1);
        inv1.setMedications(inv1Meds);
        inv1.setTotalCost(c1.getCost() + m1.getCost());
        invoiceRepository.save(inv1);

        Invoice inv2 = new Invoice();
        inv2.setPatientName(p2.getName());
        inv2.setDate(LocalDate.now());
        inv2.setTime(LocalTime.of(9, 45));
        inv2.setCares(new ArrayList<>(List.of(c1, c2)));
        inv2.setMedications(new ArrayList<>(List.of(m2)));
        inv2.setTotalCost(c1.getCost() + c2.getCost() + m2.getCost());
        invoiceRepository.save(inv2);
    }

    private static Medication med(String name, double cost) {
        Medication m = new Medication();
        m.setName(name);
        m.setCost(cost);
        return m;
    }

    private static Care care(String name, double cost) {
        Care c = new Care();
        c.setName(name);
        c.setCost(cost);
        return c;
    }

    private static User user(String username, String email, String password) {
        User u = new User();
        u.setUsername(username);
        u.setEmail(email);
        u.setPassword(password);
        u.setEnabled(true);
        return u;
    }
}
