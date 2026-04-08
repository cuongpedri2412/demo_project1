package com.example.spring1_projectdemo.service;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@Lazy
public class EmailService implements MessageService {
    @Value("${app.message}")
    private String message;
    @PostConstruct
    public void init(){
        System.out.println("EmailService Init.");
    }
    @Override
    public void sendMessage(){
        System.out.println("Email Sending: " + message);
    }
    @PreDestroy
    public void destroy(){
        System.out.println("EmailService Destroy.");
    }


}
