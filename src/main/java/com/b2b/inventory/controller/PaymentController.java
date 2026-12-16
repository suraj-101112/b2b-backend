package com.b2b.inventory.controller;

import com.b2b.inventory.model.Payment;
import com.b2b.inventory.repository.PaymentRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentRepository paymentRepository;

    public PaymentController(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    @GetMapping
    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Payment createPayment(@Valid @RequestBody Payment payment) {
        payment.setPaymentId(null);
        if (payment.getPaymentDate() == null) {
            payment.setPaymentDate(LocalDateTime.now());
        }
        if (payment.getPaymentStatus() == null || payment.getPaymentStatus().isBlank()) {
            payment.setPaymentStatus("Pending");
        }
        return paymentRepository.save(payment);
    }

    @PatchMapping("/{id}/status")
    public Payment updatePaymentStatus(@PathVariable String id, @RequestBody Map<String, String> payload) {
        String status = payload.getOrDefault("paymentStatus", "").trim();
        if (status.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "paymentStatus is required");
        }
        Payment existing = paymentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Payment ID not found"));
        existing.setPaymentStatus(status);
        return paymentRepository.save(existing);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletePayment(@PathVariable String id) {
        if (!paymentRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Payment ID not found");
        }
        paymentRepository.deleteById(id);
    }
}
