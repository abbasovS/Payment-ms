package com.example.mspayment.service;

import com.example.mspayment.model.request.PaymentCriteria;
import com.example.mspayment.model.request.PaymentRequest;
import com.example.mspayment.model.response.PageableByResponse;
import com.example.mspayment.model.response.PaymentResponse;

import java.util.List;

public interface PaymentService {

    void savePayment(PaymentRequest paymentRequest);
    PaymentResponse getPaymentById(Long id);
    PageableByResponse getAllPayments(int page, int count, PaymentCriteria criteria);
    void deletePaymentById(Long id);
    void updatePayment( Long id,PaymentRequest paymentRequest);

}
