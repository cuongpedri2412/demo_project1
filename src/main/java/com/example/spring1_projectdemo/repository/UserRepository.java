package com.example.spring1_projectdemo.repository;

import org.springframework.stereotype.Repository;

@Repository
public class UserRepository {
    public void save(){
        System.out.println("Saving user...");
    }

}
