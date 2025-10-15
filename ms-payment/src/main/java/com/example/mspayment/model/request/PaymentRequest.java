package com.example.mspayment.model.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;

import static lombok.AccessLevel.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = PRIVATE)
public class PaymentRequest {
    @NotBlank(message = "description cannot be empty ")
    String description;
    @NotBlank(message = "description cannot be empty ")
    String currency;
    @Min(1)
    @Max(1000)
    BigDecimal amount;
}
