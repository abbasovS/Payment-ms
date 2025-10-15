package com.example.mspayment.service.impl;

import com.example.mspayment.client.CountryClient;
import com.example.mspayment.entity.PaymentEntity;
import com.example.mspayment.exception.NotFoundException;
import com.example.mspayment.mapper.PaymentMapper;
import com.example.mspayment.model.request.PaymentCriteria;
import com.example.mspayment.model.request.PaymentRequest;
import com.example.mspayment.model.response.PageableByResponse;
import com.example.mspayment.model.response.PaymentResponse;
import com.example.mspayment.repository.PaymentRepository;
import com.example.mspayment.service.PaymentService;
import com.example.mspayment.service.specifaction.PaymentSpecification;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;
import static com.example.mspayment.constant.ExceptionConstant.COUNTRY_NOT_FOUND_CODE;
import static com.example.mspayment.constant.ExceptionConstant.COUNTRY_NOT_FOUND_MESSAGE;
import static org.springframework.data.domain.Sort.Direction.*;

@Slf4j
@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PaymentServiceImpl implements PaymentService {

    final PaymentRepository paymentRepository;
    final CountryClient countryClient;

    @Override
    public void savePayment(PaymentRequest paymentRequest) {
        log.info("Saving payment");
           countryClient.getCountries(paymentRequest.getCurrency()).stream()
                   .filter(country->country.getRemainingLimit().compareTo(paymentRequest.getAmount()) > 0).
                   findFirst().orElseThrow(()->new NotFoundException(String.format(COUNTRY_NOT_FOUND_MESSAGE,paymentRequest.getAmount()
                           ,paymentRequest.getCurrency()),COUNTRY_NOT_FOUND_CODE));

           paymentRepository.save(PaymentMapper.toEntity(paymentRequest));
           log.info("Payment saved");

    }


    @Override
    public PageableByResponse getAllPayments(int page, int count, PaymentCriteria criteria) {
        log.info("Getting all payments");
        var pageable = PageRequest.of(page, count, Sort.by(DESC, "id"));

        var pageablePayments= paymentRepository.findAll(new PaymentSpecification(criteria),pageable);


       var payments= pageablePayments.getContent().stream().map(PaymentMapper::toResponse).collect(Collectors.toList());
         return  PageableByResponse.builder()
                 .payments(payments)
                 .hasNextPage(pageablePayments.hasNext())
                 .totalElements(pageablePayments.getTotalElements())
                 .totalPages(pageablePayments.getTotalPages())
                 .build();
    }

    @Override
    public void updatePayment(Long id, PaymentRequest paymentRequest) {
        log.info("Updating payment");
        PaymentEntity paymentEntity = fetchPayment(id);
        paymentEntity.setAmount(paymentRequest.getAmount());
        paymentEntity.setDescription(paymentRequest.getDescription());
        log.info("Payment updated");
        paymentRepository.save(paymentEntity);
    }

    @Override
    public void deletePaymentById(Long id) {
        log.info("Deleting payment");
        paymentRepository.deleteById(id);
        log.info("Payment deleted");

    }

    @Override
    public PaymentResponse getPaymentById(Long id) {
        log.info("Getting payment by id {}",id);
        PaymentEntity paymentEntity = fetchPayment(id);
        log.info("Payment found");
        return PaymentMapper.toResponse(paymentEntity);
    }

    private PaymentEntity fetchPayment(Long id) {
        return paymentRepository.findById(id).orElseThrow(RuntimeException::new);
    }
}
