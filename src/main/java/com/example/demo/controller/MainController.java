package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.model.Student;
import com.example.demo.repo.StudentRepo;

import jakarta.servlet.http.HttpServletRequest;



@Controller
public class MainController {

    @Autowired
    StudentRepo rep;

    @GetMapping("/")
    public String getMethodName() {
        return "mark";
    }

    @PostMapping("/mark")
    public String postMethodName(HttpServletRequest req) {
        
        int id = Integer.parseInt(req.getParameter("id"));
        int per = Integer.parseInt(req.getParameter("per"));

        Student stud = rep.findById(id);
        String h= "hi";
        stud.setPercentage(per);
        rep.save(stud);
        return "success";
    }
    
    
}
