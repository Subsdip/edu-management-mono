package com.education.email.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/email")
public class Emailcontroller {
    
    @GetMapping("/ping")
    public String ping(){
        return "Pinged";
    }

}
