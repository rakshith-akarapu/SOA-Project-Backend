package com.precisionautocare.billing.service;

import com.precisionautocare.billing.entity.Invoice;
import com.precisionautocare.billing.repository.InvoiceRepository;
import com.precisionautocare.common.exception.ConflictException;
import com.precisionautocare.common.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class InvoiceService {

    private final InvoiceRepository invoiceRepository;

    public InvoiceService(InvoiceRepository invoiceRepository) {
        this.invoiceRepository = invoiceRepository;
    }

    public Invoice createInvoice(Invoice invoice) {
        invoice.setInvoiceDate(LocalDate.now());
        invoice.setStatus("UNPAID");
        return invoiceRepository.save(invoice);
    }

    public List<Invoice> getAllInvoices() {
        return invoiceRepository.findAll();
    }

    public Invoice getInvoiceById(Long id) {
        return invoiceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Invoice not found: " + id));
    }

    public Invoice markAsPaid(Long id) {
        Invoice invoice = getInvoiceById(id);
        if ("PAID".equals(invoice.getStatus())) {
            throw new ConflictException("Invoice is already marked as PAID");
        }
        invoice.setStatus("PAID");
        return invoiceRepository.save(invoice);
    }

    public void deleteInvoice(Long id) {
        Invoice existing = getInvoiceById(id);
        invoiceRepository.delete(existing);
    }
}
