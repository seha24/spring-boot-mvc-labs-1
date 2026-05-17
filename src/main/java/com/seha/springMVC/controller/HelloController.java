package com.seha.springMVC.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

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


    // controller method: read HTML form data and add data to the model using @RequestParam annotation
    @GetMapping("/processFormVersion3")
    public String processFormVersion3(@RequestParam("studentName") String parameter1, Model model){

        //convert to uppercase
        parameter1 = parameter1.toUpperCase();

        //create a new message
        String message1 = "Hello " + parameter1;

        //add the new message to the model
        model.addAttribute("attributeName_message1",message1);

        return "hello-version-2";
    }


/*
    // controller method: read HTML form data and add data to the model
    @GetMapping("/processFormVersion2")
    public String processFormVersion2(HttpServletRequest request, Model model){

        //read request parameter from the HTML Form
        String parameter1 = request.getParameter("studentName");

        //convert to uppercase
        parameter1 = parameter1.toUpperCase();

        //create a new message
        String message1 = "Hello " + parameter1;


        //add the new message to the model
        model.addAttribute("attributeName_message1",message1);

        return "hello-version-2";
    }
*/

}
