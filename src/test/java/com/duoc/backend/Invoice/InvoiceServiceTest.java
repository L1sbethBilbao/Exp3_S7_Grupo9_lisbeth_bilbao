package com.duoc.backend.Invoice;

import com.duoc.backend.care.Care;
import com.duoc.backend.care.CareRepository;
import com.duoc.backend.medication.Medication;
import com.duoc.backend.medication.MedicationRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class InvoiceServiceTest {

    @Mock
    private InvoiceRepository invoiceRepository;

    @Mock
    private MedicationRepository medicationRepository;

    @Mock
    private CareRepository careRepository;

    @InjectMocks
    private InvoiceService invoiceService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldReturnInvoices() {
        Invoice invoice = new Invoice();
        invoice.setId(1L);
        when(invoiceRepository.findAll()).thenReturn(List.of(invoice));

        Iterable<Invoice> result = invoiceService.getAllInvoices();

        assertEquals(1, ((List<Invoice>) result).size());
        verify(invoiceRepository, times(1)).findAll();
    }

    @Test
    void shouldReturnInvoiceById() {
        Invoice invoice = new Invoice();
        invoice.setId(10L);
        when(invoiceRepository.findById(10L)).thenReturn(Optional.of(invoice));

        Invoice result = invoiceService.getInvoiceById(10L);

        assertEquals(10L, result.getId());
        verify(invoiceRepository, times(1)).findById(10L);
    }

    @Test
    void shouldReturnNullWhenInvoiceNotFound() {
        when(invoiceRepository.findById(404L)).thenReturn(Optional.empty());

        Invoice result = invoiceService.getInvoiceById(404L);

        assertNull(result);
        verify(invoiceRepository, times(1)).findById(404L);
    }

    @Test
    void shouldSaveInvoiceAndCalculateTotalCost() {
        Medication medication = new Medication();
        medication.setId(1L);
        medication.setCost(9000.0);
        Care care = new Care();
        care.setId(3L);
        care.setCost(15000.0);

        Invoice invoice = new Invoice();
        invoice.setMedications(List.of(medication));
        invoice.setCares(List.of(care));

        when(medicationRepository.findAllById(List.of(1L))).thenReturn(List.of(medication));
        when(careRepository.findAllById(List.of(3L))).thenReturn(List.of(care));
        when(invoiceRepository.save(invoice)).thenReturn(invoice);

        Invoice result = invoiceService.saveInvoice(invoice);

        assertEquals(24000.0, result.getTotalCost());
        verify(invoiceRepository, times(1)).save(invoice);
    }

    @Test
    void shouldThrowWhenAnyMedicationDoesNotExist() {
        Medication medication = new Medication();
        medication.setId(1L);
        Care care = new Care();
        care.setId(3L);

        Invoice invoice = new Invoice();
        invoice.setMedications(List.of(medication));
        invoice.setCares(List.of(care));

        when(medicationRepository.findAllById(List.of(1L))).thenReturn(List.of());

        assertThrows(IllegalArgumentException.class, () -> invoiceService.saveInvoice(invoice));
    }

    @Test
    void shouldThrowWhenAnyCareDoesNotExist() {
        Medication medication = new Medication();
        medication.setId(1L);
        Care care = new Care();
        care.setId(3L);

        Invoice invoice = new Invoice();
        invoice.setMedications(List.of(medication));
        invoice.setCares(List.of(care));

        when(medicationRepository.findAllById(List.of(1L))).thenReturn(List.of(medication));
        when(careRepository.findAllById(List.of(3L))).thenReturn(List.of());

        assertThrows(IllegalArgumentException.class, () -> invoiceService.saveInvoice(invoice));
    }

    @Test
    void shouldDeleteInvoice() {
        invoiceService.deleteInvoice(6L);

        verify(invoiceRepository, times(1)).deleteById(6L);
    }
}
