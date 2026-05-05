package com.example.exam.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI examOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Exam Management API")
                        .description("REST API for managing exams, registrations, rooms, results and papers")
                        .version("v1.0.0")
                        .contact(new Contact()
                                .name("com.example")
                                .email("admin@example.com")));
    }
}
