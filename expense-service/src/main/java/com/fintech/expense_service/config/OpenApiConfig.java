package com.fintech.expense_service.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI expenseServiceOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Fintech Expense Service API")
                        .description("REST APIs for managing user expenses, filtering, pagination, and spending analytics")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Sachin Chaurasia")
                                .email("sachin@fintech.com")));
    }
}