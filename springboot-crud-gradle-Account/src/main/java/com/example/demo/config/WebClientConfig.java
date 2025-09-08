package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Bean
    public WebClient webClient(WebClient.Builder builder) {
        // Set base URL of MS-B. Could also be service name in Docker/K8s.
        return builder
                .baseUrl("http://localhost:8090")
                .build();
    }
}
