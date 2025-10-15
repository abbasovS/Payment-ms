package com.example.mspayment.model.client;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.beans.factory.FactoryBeanNotInitializedException;

import java.math.BigDecimal;

import static lombok.AccessLevel.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = PRIVATE)
public class CountryDto {
    String name;
    BigDecimal remainingLimit;
}
