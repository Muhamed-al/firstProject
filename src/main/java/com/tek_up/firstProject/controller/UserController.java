package com.tek_up.firstProject.controller;

import com.tek_up.firstProject.config.AppProperties;
import com.tek_up.firstProject.entities.User;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {

    private final AppProperties appProperties;

    public UserController(AppProperties appProperties) {
        this.appProperties = appProperties;
    }


    @GetMapping("/test")
    public String test(){
        return appProperties.getName()  + " " + appProperties.getVersion() + " " + appProperties.getAuthor();
    }

    @GetMapping("/users/{id}/{name}")
    public String getUserById(@PathVariable Long id,
                              @PathVariable String name){
        // check if user exists in the database
        return "User with id " + id + " was found" + " " + name;
    }


    @GetMapping("/users/search")
    public String searchUser(@RequestParam String name,
                             @RequestParam String cin ,
                             @RequestParam String region ,
                             @RequestParam String role){
        // check if user exists in the database
        return "User with name " + name + " was found" + " " + cin + " " + region + " " + role;
    }

    @PostMapping("/users/create")
    public User createUser(@RequestBody User user){
        // save user in the database
        System.out.println("User added to the database : " + user);
        return user;
    }




}



