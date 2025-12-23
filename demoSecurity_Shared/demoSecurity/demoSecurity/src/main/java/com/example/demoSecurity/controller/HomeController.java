package com.example.demoSecurity.controller;


import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

        @GetMapping("/")
        public String home(HttpServletRequest request){
            return "helloworld"+request.getSession().getId();
        }

        @GetMapping("/about")
        public String about(){
            return "hi springboot";
        }


    }


