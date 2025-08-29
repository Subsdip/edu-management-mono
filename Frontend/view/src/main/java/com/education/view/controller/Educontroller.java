package com.education.view.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class Educontroller {
    
    @GetMapping("/home")
    public String showPages(){
        return "main";
    }

    @GetMapping("/schedule")
    public String showSchedule(){
        return "events/scheduleclass";
    }

    @GetMapping("/view")
    public String showView(){
        return "events/viewcourse";
    }

    @GetMapping("/search")
    public String showSearchClass(){
        return "events/searchallclasses";
    }
}
