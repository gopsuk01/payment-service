package com.gp.payment_service.controller;

import com.gp.payment_service.entities.Payment;
import com.gp.payment_service.service.PaymentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payment")
@Slf4j
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/do-payment")
    public ResponseEntity<Payment> createPayment(@RequestBody Payment payment){
        log.info("Payment request : {}", payment);
        return ResponseEntity.status(HttpStatus.CREATED).body(paymentService.doPayment(payment));
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<Payment> getPaymentByOrderId(@PathVariable Integer orderId){
        log.info("getPaymentByOrderId OrderId : {}", orderId);
        return ResponseEntity.status(HttpStatus.OK).body(paymentService.getPaymentByOrderId(orderId));
    }
}
