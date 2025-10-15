package com.example.mspayment.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class SwaggerConfig {
    @Bean
    public OpenAPI paymentApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("MS-Payment API")
                        .version("1.0.0")
                        .description("Bu API Payment mikroservisinin REST endpointlərini sənədləşdirir.")
                        .contact(new Contact()
                                .name("Senan Abbasov")
                                .email("senanabbasov55@gmail .com")
                                .url("https://github.com/abbasovS"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("http://springdoc.org")));



    }

}
