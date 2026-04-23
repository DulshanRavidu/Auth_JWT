package com.auth.demo.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
public class HomeController {

   @GetMapping  
      public String getHello(){
        return "hi";
      }
   
   @PostMapping("/login")
      public String login(){
              return "login user";
   }
   
   }
   

