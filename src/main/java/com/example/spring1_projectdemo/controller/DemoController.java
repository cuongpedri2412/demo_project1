package com.example.spring1_projectdemo.controller;

import com.example.spring1_projectdemo.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    private final UserService userService;

    public DemoController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/test")
    public String test() {
        userService.process();
        return "OK";
    }
}
