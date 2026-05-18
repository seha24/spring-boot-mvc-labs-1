package com.seha.springMVC.controller;


import com.seha.springMVC.model.Student;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class StudentController {

    @Value("${countries}")
    List<String> countries1;

    @Value("${languages}")
    List<String> languages1;

    @Value("${systems}")
    List<String> favoriteOS1;

    @GetMapping("/showStudentForm")
    public String showStudentForm(Model model){

        //create a Student object
        Student student1 = new Student();
        //Student student1 = new Student("Edward","Teach","England");

        //add the student object to the model as a value with an attribute name
        model.addAttribute("attributeName_student",student1);

        //add the list of countries1 to the model
        model.addAttribute("attributeName_countriesList", countries1);

        //add the list of languages1 to the model
        model.addAttribute("attributeName_favoriteLanguagesList", languages1);

        //add the list of favoriteOS1 to the model
        model.addAttribute("attributeName_favoriteSystemsList", favoriteOS1);

        return "student-form";
    }

    @PostMapping("/processStudentForm")
    public String processStudentForm(@ModelAttribute("attributeName_student") Student aStudent){

        //log input data
        System.out.println("Form submitted:\t" + aStudent);

        //to uppercase
        aStudent.setFirstName(aStudent.getFirstName().toUpperCase());
        aStudent.setLastName(aStudent.getLastName().toUpperCase());

        return "student-confirmation";
    }

}
