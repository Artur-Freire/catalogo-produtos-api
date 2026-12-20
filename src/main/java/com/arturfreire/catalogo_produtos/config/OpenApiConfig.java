package com.arturfreire.catalogo_produtos.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI catalogoOpenAPI() {
        return new OpenAPI().info(new Info()
                .title("API Catálogo de Produtos")
                .version("1.0.0")
                .description("CRUD de produtos com filtro por categoria, paginação e ordenação."));
    }

    
}