package org.vc.perfumestoreproject.controller.rest;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.vc.perfumestoreproject.enums.PaymentStatus;
import org.vc.perfumestoreproject.entity.Payment;
import org.vc.perfumestoreproject.service.PaymentService;

import java.util.List;

@RestController()
@RequestMapping("/api")
public class PaymentController {

    private final PaymentService paymentService;
    public PaymentController(PaymentService paymentService){
        this.paymentService = paymentService;
    }

    @PostMapping("/orders/{orderId}/payment")
    public ResponseEntity<Payment> addPayment(
            @PathVariable Long orderId,
            @RequestBody Payment incomingPayment){

        Payment payment = paymentService.addPayment(orderId, incomingPayment);

        return ResponseEntity.status(HttpStatus.CREATED).body(payment);
    }

    @GetMapping("/payments")
    public List<Payment> getAllPayments(){
        return paymentService.getAllPayments();
    }

    @GetMapping("/payments/{id}")
    public List<Payment> getPaymentsByOrderId(@PathVariable Long id){
        return paymentService.getPaymentByOrderId(id);
    }


    @DeleteMapping("/payment/{id}")
    public ResponseEntity<Void> deletePayment(@PathVariable Long id){
        paymentService.deletePayment(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("orders/{paymentId}/status")
    public ResponseEntity<Void> updatePayment(@PathVariable Long paymentId,
                                              @RequestParam PaymentStatus status){
        paymentService.updatePayment(paymentId, status);
        return ResponseEntity.noContent().build();
    }
}
