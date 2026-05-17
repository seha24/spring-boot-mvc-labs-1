package com.seha.springMVC.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HelloController {

// controller method: show initial HTML form
@GetMapping("/showForm")
public String showForm(){
    return "hello-form";
}

// controller method: process the HTML form
@GetMapping("/processForm")
public String processForm(){
    return "hello";
}
}
