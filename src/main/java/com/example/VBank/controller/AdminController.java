package com.example.VBank.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminController {
    @GetMapping("VBank")
    public String showIndexPage(){
        return "index";
    }
}
