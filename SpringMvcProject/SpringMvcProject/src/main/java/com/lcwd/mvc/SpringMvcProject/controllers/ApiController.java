package com.lcwd.mvc.SpringMvcProject.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api")
public class ApiController {

    @RequestMapping(value = "/hello", method = RequestMethod.GET)
    public  String helloApi(){
        return "Hello, How are u today!!";
    }

    @RequestMapping(value = "/users", method = RequestMethod.GET)
    public List< String> getUserData(){
        return Arrays.asList("Ram","Abhishek","Kalyani");
    }

    @RequestMapping(value="/create-user", method =  RequestMethod.POST)
    public String  createUser(){
        System.out.println("create user");
        return "user created !!";
    }
}
