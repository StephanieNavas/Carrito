package com.carrito.carrito_api.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.*;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI carritoOpernAPI(){
        return new OpenAPI()
                .info(new Info()
                        .title("Carrito API")
                        .description("Documentacionde la API del carrito")
                        .version("1.0.0"));
    }
}
