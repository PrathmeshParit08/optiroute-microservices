package com.optiroute.order.controller;

import com.optiroute.order.dto.PaymentInitiationRequest;
import com.optiroute.order.dto.PaymentRedirectResponse;
import com.optiroute.order.service.PaymentService;
import jakarta.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payment")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    private String getCurrentUserEmail(HttpServletRequest request) {
        String email = request.getHeader("X-Email");
        if (email == null) {
            throw new RuntimeException("Missing X-Email header from API Gateway");
        }
        return email;
    }

    @PostMapping("/initiate")
    public ResponseEntity<PaymentRedirectResponse> initiatePayment(
            HttpServletRequest requestHeader,
            @RequestBody PaymentInitiationRequest request) {

        String email = getCurrentUserEmail(requestHeader);
        PaymentRedirectResponse response = paymentService.initiatePayment(request.getRouteId(), email);

        return ResponseEntity.ok(response);
    }

    @PostMapping("/confirm/{paymentId}")
    public ResponseEntity<String> confirmPayment(
            @PathVariable Long paymentId) {

        paymentService.confirmPayment(paymentId);
        return ResponseEntity.ok("PAYMENT_CONFIRMED");
    }

    @PostMapping("/fail/{paymentId}")
    public ResponseEntity<String> failPayment(
            @PathVariable Long paymentId) {

        paymentService.failPayment(paymentId);
        return ResponseEntity.ok("PAYMENT_FAILED");
    }

    @PostMapping("/retry/{paymentId}")
    public ResponseEntity<PaymentRedirectResponse> retryPayment(
            @PathVariable Long paymentId) {

        PaymentRedirectResponse response = paymentService.retryPayment(paymentId);

        return ResponseEntity.ok(response);
    }
}
