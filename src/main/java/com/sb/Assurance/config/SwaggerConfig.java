package com.sb.Assurance.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    private static final String SCHEME_NAME = "bearerAuth";

    @Bean
    public OpenAPI assuranceOpenAPI() {
        return new OpenAPI()
            .info(new Info()
                .title("Assurance API")
                .description("API REST de gestion des assurances automobiles\n\n" +
                    "**Authentification :** utiliser `/api/auth/signin` pour obtenir un token JWT, " +
                    "puis cliquer sur **Authorize** et saisir : `Bearer <votre_token>`")
                .version("2.0.0")
                .contact(new Contact().name("Assurance Team").email("contact@assurance.com"))
                .license(new License().name("Apache 2.0")))
            .addSecurityItem(new SecurityRequirement().addList(SCHEME_NAME))
            .components(new Components()
                .addSecuritySchemes(SCHEME_NAME, new SecurityScheme()
                    .name(SCHEME_NAME)
                    .type(SecurityScheme.Type.HTTP)
                    .scheme("bearer")
                    .bearerFormat("JWT")
                    .description("Token JWT obtenu via /api/auth/signin")));
    }
}
