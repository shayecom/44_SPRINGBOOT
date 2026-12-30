package com.example.firstProject.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FirstProjectController {

    @GetMapping("/test")
    public String testController() {
        return "Controller is working properly";
    }

}
