package com.example.Day1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class hello {

    @GetMapping("/")
    public  String greeting(){
        return "Good Morning";
    }

    @GetMapping("/about")
    public  String about(){
        return "THis is the about page";
    }

    @GetMapping("/ContactUs")
    public  String ContactUs(){
        return "THis is the ContactUs page";
    }

}
