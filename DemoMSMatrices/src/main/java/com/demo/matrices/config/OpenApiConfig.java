package com.demo.matrices.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI openAPI(@Value("${app.openapi.server-url:http://localhost:8080}") String serverUrl) {
        return new OpenAPI()
                .info(new Info()
                        .title("MINSA-DENGUE · DemoMSMatrices")
                        .version("v1")
                        .description("Matrices semanales de casos de dengue por departamento (HU001)"))
                .servers(List.of(new Server().url(serverUrl).description("API Gateway")));
    }
}
