package com.unir.ms_books_payments.controller;

import com.unir.ms_books_payments.dominio.Payment;
import com.unir.ms_books_payments.dto.PaymentRequestDto; // Asegúrate de usar el nombre de tu DTO
import com.unir.ms_books_payments.dto.PaymentResponseDto;
import com.unir.ms_books_payments.service.PaymentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping
    public ResponseEntity<Payment> createPayment(@RequestBody PaymentRequestDto request) {
        Payment newPayment = paymentService.createPayment(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(newPayment);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PaymentResponseDto> findById(@PathVariable Long id) {
        return ResponseEntity.ok(paymentService.getPaymentDetails(id));
    }

    @GetMapping
    public ResponseEntity<List<Payment>> findAll() {
        return ResponseEntity.ok(paymentService.getAllPayments());
    }

}
