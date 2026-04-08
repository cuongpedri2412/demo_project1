package com.example.spring1_projectdemo.service;

import com.example.spring1_projectdemo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final MessageService messageService;
    private final UserRepository repo;

    public UserService(@Qualifier("emailService") MessageService messageService, UserRepository repo){
        this.messageService = messageService;
        this.repo = repo;

    }
    public void process(){
        messageService.sendMessage();
        repo.save();
    }




}
