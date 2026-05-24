package org.example.bai3.controller;

import jakarta.validation.Valid;
import org.example.bai3.dto.PaymentRequest;
import org.example.bai3.dto.RefundRequest;
import org.example.bai3.entity.Transaction;
import org.example.bai3.service.PaymentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST Controller cho Payment Gateway.
 * Controller chỉ đảm nhận việc nhận request và trả response —
 * không chứa bất kỳ logic bảo mật nào.
 */
@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    /**
     * POST /api/payments/domestic
     * Thanh toán nội địa — không yêu cầu header bảo mật.
     */
    @PostMapping("/domestic")
    public ResponseEntity<Transaction> domestic(@Valid @RequestBody PaymentRequest request) {
        Transaction tx = paymentService.processDomesticPayment(request);
        return ResponseEntity.ok(tx);
    }

    /**
     * POST /api/payments/international
     * Thanh toán quốc tế — yêu cầu Header X-OTP (kiểm tra bởi Aspect).
     */
    @PostMapping("/international")
    public ResponseEntity<Transaction> international(@Valid @RequestBody PaymentRequest request) {
        Transaction tx = paymentService.processInternationalPayment(request);
        return ResponseEntity.ok(tx);
    }

    /**
     * POST /api/payments/refund
     * Hoàn tiền — yêu cầu Header X-Role: MANAGER (kiểm tra bởi Aspect).
     */
    @PostMapping("/refund")
    public ResponseEntity<Transaction> refund(@Valid @RequestBody RefundRequest request) {
        Transaction tx = paymentService.processRefund(request);
        return ResponseEntity.ok(tx);
    }
}
