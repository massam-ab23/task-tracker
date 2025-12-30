package com.massam.task_tracker.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI taskTrackerOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("Task Tracker API")
                        .description("Spring Boot REST API for managing tasks (CRUD + filtering).")
                        .version("v1"));
    }
}
