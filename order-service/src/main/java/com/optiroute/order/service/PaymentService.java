package com.optiroute.order.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.optiroute.order.dto.PaymentRedirectResponse;
import com.optiroute.order.dto.RouteDto;
import com.optiroute.order.entity.Payment;
import com.optiroute.order.entity.PaymentStatus;
import com.optiroute.order.client.RouteServiceClient;
import com.optiroute.order.repository.PaymentRepository;

@Service
public class PaymentService {

    @Autowired
    private RouteServiceClient routeServiceClient;

    @Autowired
    private PaymentRepository paymentRepository;

    public PaymentRedirectResponse initiatePayment(Long routeId, String userEmail) {
        RouteDto route = routeServiceClient.getRouteById(routeId);
        if (route == null)
            throw new RuntimeException("Route not found");

        Payment payment = new Payment();
        payment.setRouteId(routeId);
        payment.setUserEmail(userEmail);
        payment.setAmount(route.getCost());
        payment.setStatus(PaymentStatus.PENDING);

        payment = paymentRepository.save(payment);

        return PaymentRedirectResponse.builder()
                .paymentUrl("/payment?paymentId=" + payment.getId())
                .routeId(routeId)
                .amount(route.getCost())
                .build();
    }

    @Transactional
    public Payment confirmPayment(Long paymentId) {
        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        if (payment.getStatus() == PaymentStatus.SUCCESS) {
            return payment;
        }

        payment.setStatus(PaymentStatus.SUCCESS);
        return paymentRepository.save(payment);
    }

    @Transactional
    public Payment failPayment(Long paymentId) {
        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        if (payment.getStatus() == PaymentStatus.SUCCESS) {
            throw new RuntimeException("Payment already successful");
        }

        payment.setStatus(PaymentStatus.FAILED);
        return paymentRepository.save(payment);
    }

    @Transactional
    public PaymentRedirectResponse retryPayment(Long paymentId) {
        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        if (payment.getStatus() != PaymentStatus.FAILED) {
            throw new RuntimeException("Only failed payments can be retried");
        }

        payment.setStatus(PaymentStatus.RETRY);
        paymentRepository.save(payment);

        return PaymentRedirectResponse.builder()
                .paymentUrl("/payment?paymentId=" + payment.getId())
                .routeId(payment.getRouteId())
                .amount(payment.getAmount())
                .build();
    }
}
