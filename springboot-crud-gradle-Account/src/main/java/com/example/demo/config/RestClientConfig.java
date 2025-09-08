package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

//we are exlicitely doing java config based confguration to register bean because RestClient,WebClient class is not annotatted with @component already so we can not inject bean directly using @autowired its not available in contailer
//me already webClient thru communicate kelay this is I am doing to know how to also communicate usong restClient
@Configuration
public class RestClientConfig {
    @Bean
    public RestClient restClient(RestClient.Builder builder) {
        return builder
                .baseUrl("http://localhost:8090") // Your target MS URL
                .build();
    }
}
