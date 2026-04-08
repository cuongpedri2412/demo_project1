package com.example.spring1_projectdemo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    @Bean
    public String CustomBean(){
        return "Custom bean from @Configuration";
    }
}
