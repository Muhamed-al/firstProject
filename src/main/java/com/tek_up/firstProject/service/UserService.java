package com.tek_up.firstProject.service;


import org.springframework.stereotype.Service;

@Service
public class UserService {

    public String sayHello(String name) {
        return "Hello " + name;
    }
}



