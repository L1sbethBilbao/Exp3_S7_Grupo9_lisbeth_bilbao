package com.duoc.backend.Invoice;

import com.duoc.backend.care.Care;
import com.duoc.backend.medication.Medication;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class InvoiceControllerTest {

    @Mock
    private InvoiceService invoiceService;

    @InjectMocks
    private InvoiceController invoiceController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldGetAllInvoices() {
        Invoice invoice = new Invoice();
        invoice.setId(1L);
        when(invoiceService.getAllInvoices()).thenReturn(List.of(invoice));

        List<Invoice> result = invoiceController.getAllInvoices();

        assertEquals(1, result.size());
        verify(invoiceService, times(1)).getAllInvoices();
    }

    @Test
    void shouldGetInvoiceById() {
        Invoice invoice = new Invoice();
        invoice.setId(2L);
        when(invoiceService.getInvoiceById(2L)).thenReturn(invoice);

        Invoice result = invoiceController.getInvoiceById(2L);

        assertEquals(2L, result.getId());
    }

    @Test
    void shouldSaveInvoice() {
        Invoice invoice = new Invoice();
        invoice.setPatientName("Firulais");
        when(invoiceService.saveInvoice(invoice)).thenReturn(invoice);

        Invoice result = invoiceController.saveInvoice(invoice);

        assertEquals("Firulais", result.getPatientName());
    }

    @Test
    void shouldDeleteInvoice() {
        invoiceController.deleteInvoice(9L);

        verify(invoiceService, times(1)).deleteInvoice(9L);
    }

    @Test
    void shouldReturnNotFoundWhenGeneratingPdfWithoutInvoice() {
        when(invoiceService.getInvoiceById(999L)).thenReturn(null);

        ResponseEntity<byte[]> result = invoiceController.generateInvoicePdf(999L);

        assertEquals(HttpStatus.NOT_FOUND, result.getStatusCode());
    }

    @Test
    void shouldGenerateInvoicePdfWhenInvoiceExists() {
        Care care = new Care();
        care.setName("Consulta");
        care.setCost(12000.0);

        Medication medication = new Medication();
        medication.setName("Antibiotico");
        medication.setCost(8000.0);

        Invoice invoice = new Invoice();
        invoice.setId(7L);
        invoice.setPatientName("Michi");
        invoice.setCares(List.of(care));
        invoice.setMedications(List.of(medication));
        invoice.setTotalCost(20000.0);
        when(invoiceService.getInvoiceById(7L)).thenReturn(invoice);

        ResponseEntity<byte[]> result = invoiceController.generateInvoicePdf(7L);

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertNotNull(result.getBody());
    }
}
