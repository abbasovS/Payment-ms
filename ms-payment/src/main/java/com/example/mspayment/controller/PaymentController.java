package com.example.mspayment.controller;
import com.example.mspayment.model.request.PaymentCriteria;
import com.example.mspayment.model.request.PaymentRequest;
import com.example.mspayment.model.response.PageableByResponse;
import com.example.mspayment.model.response.PaymentResponse;
import com.example.mspayment.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static org.springframework.http.HttpStatus.*;

@RestController
@RequestMapping("api/payments")
@RequiredArgsConstructor
public class PaymentController {
    private final PaymentService paymentService;

   @PostMapping("/save")
   @ResponseStatus(CREATED)
    public void savePayment(@Valid @RequestBody PaymentRequest paymentRequest){

       paymentService.savePayment(paymentRequest);
   }


   @GetMapping("/all")
    public PageableByResponse getAllPayments(@RequestParam int page, @RequestParam int count, PaymentCriteria criteria){
       System.out.println(paymentService.getAllPayments(page, count, criteria));
       return paymentService.getAllPayments(page,count,criteria);

   }

   @PutMapping("/uptade/{id}")
    public void updatePayment(@PathVariable Long id,@RequestBody PaymentRequest paymentRequest){
       paymentService.updatePayment(id, paymentRequest);
   }

   @DeleteMapping("{id}")
    public void deletePaymentById(@PathVariable Long id){
       paymentService.deletePaymentById(id);
   }

   @GetMapping("{id}")
    public PaymentResponse getPaymentById(@PathVariable Long id){
       return paymentService.getPaymentById(id);
    }
}
