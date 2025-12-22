package com.lcwd.mvc.SpringMvcProject.controllers;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class AdminController {
    @RequestMapping("/login")
    public  String showLoginPage(){
        System.out.println("Login page");
        return  "login";
    }
}
