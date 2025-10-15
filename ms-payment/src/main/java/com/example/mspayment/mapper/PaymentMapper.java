package com.example.mspayment.mapper;

import com.example.mspayment.entity.PaymentEntity;
import com.example.mspayment.model.request.PaymentRequest;
import com.example.mspayment.model.response.PaymentResponse;

import java.time.LocalDate;

public class PaymentMapper {
    public static PaymentEntity toEntity(PaymentRequest paymentRequest) {
        return PaymentEntity.builder()
                .description(paymentRequest.getDescription())
                .amount(paymentRequest.getAmount())
                .build();
    }


    public static PaymentResponse toResponse(PaymentEntity paymentEntity) {

        return PaymentResponse.builder()
                .id(paymentEntity.getId())
                .description(paymentEntity.getDescription())
                .amount(paymentEntity.getAmount())
                .responseAt(LocalDate.now())
                .build();
    }
}
