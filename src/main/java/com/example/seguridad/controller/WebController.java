package com.example.seguridad.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WebController {

    @GetMapping("/")
    public String index(){
        return "index";
    }
    @GetMapping("/login")
    public String login(){
        return "login";
    }

    @GetMapping("/user/home")
    public String homeUser(){
        return "user/home";
    }
    @GetMapping("/admin/home")
    public String homeAdmin(){
        return "admin/home";
    }
}
