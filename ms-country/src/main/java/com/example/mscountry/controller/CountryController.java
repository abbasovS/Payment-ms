package com.example.mscountry.controller;


import com.example.mscountry.model.CountryResponse;
import com.example.mscountry.service.CountryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping
public class CountryController {

    private final CountryService countryService;

    @GetMapping("api/countries")
    public List<CountryResponse> getCountries(@RequestParam String currency){
        return countryService.getCountries(currency);
    }

}
