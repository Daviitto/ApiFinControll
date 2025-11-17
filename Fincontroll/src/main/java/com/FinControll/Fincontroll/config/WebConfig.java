package com.FinControll.Fincontroll.config; // 🔹 Use o pacote de configuração do seu projeto

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**") // 🔹 Permite CORS em todos os endpoints (/**)
                .allowedOrigins("*") // 🔹 Permite requisições de qualquer origem
                // ❗ Para produção, troque "*" pela URL do seu app Flutter:
                // .allowedOrigins("https://seu-app-flutter.com")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS") // 🔹 Métodos permitidos
                .allowedHeaders("*") // 🔹 Permite todos os headers
                .allowCredentials(false); // 🔹 Mantenha false se não usar credenciais (cookies/sessão)
    }
}