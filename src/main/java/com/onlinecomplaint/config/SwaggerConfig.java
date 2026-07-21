package com.onlinecomplaint.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI().info(new Info()
                .title("Online Complaint Management System API")
                .version("1.0.0")
                .description("REST API for complaint registration, tracking, administration, and feedback"));
    }
}
