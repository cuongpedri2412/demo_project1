package com.example.spring1_projectdemo.lifecycle;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class LifecycleBean {
    @PostConstruct
    public void init(){
        System.out.println(">>> Lifecycle Init.");
    }
    @PreDestroy
    public void destroy(){
        System.out.println(">>> Lifecycle Destroy.");
    }
}
