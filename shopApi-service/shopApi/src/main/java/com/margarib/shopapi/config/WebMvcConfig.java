package com.margarib.shopapi.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@RequiredArgsConstructor
public class WebMvcConfig implements WebMvcConfigurer {

    private final AuthInterceptor authInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(authInterceptor)
                .addPathPatterns("/v1/**") // Применять ко всем v1 эндпоинтам
                .excludePathPatterns(
                        "/v1/auth/**",      // Исключить регистрацию/логин
                        "/swagger-ui.html", // Исключить Swagger
                        "/swagger-ui/**",
                        "/v3/api-docs/**"
                );
    }
}