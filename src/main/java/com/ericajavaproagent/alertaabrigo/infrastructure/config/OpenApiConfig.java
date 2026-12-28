package com.ericajavaproagent.alertaabrigo.infrastructure.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("AlertaAbrigo API")
                        .version("1.0.0")
                        .description("Plataforma de Gestao de Crises, Alertas e Abrigos de Emergencia")
                        .contact(new Contact().name("Erica Leandra Da Silva")));
    }
}
