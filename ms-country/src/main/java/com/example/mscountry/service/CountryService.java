package com.example.mscountry.service;

import com.example.mscountry.model.CountryResponse;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service

public class CountryService {

    public List<CountryResponse>getCountries(String currency) {
        if(currency.equals("USD")) {
            return List.of(new CountryResponse("USD", BigDecimal.valueOf(2000)),
                    new CountryResponse("GER",BigDecimal.valueOf(5000)));
        }

        return new ArrayList<>();
    }
}
