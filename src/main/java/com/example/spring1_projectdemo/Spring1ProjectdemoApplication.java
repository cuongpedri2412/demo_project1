package com.example.spring1_projectdemo;

import com.example.spring1_projectdemo.lifecycle.LifecycleBean;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class Spring1ProjectdemoApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context =
                SpringApplication.run(Spring1ProjectdemoApplication.class, args);

        System.out.println(">>> APP STARTED");

        // Test prototype bean
        context.getBean(LifecycleBean.class);

        // Đóng app để thấy destroy
//        context.close();
    }

}
