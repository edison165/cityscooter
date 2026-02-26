package com.cesde.cityscooter.controllers;

import com.cesde.cityscooter.services.HelloWorldServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HelloWorldController {
    @Autowired
    private HelloWorldServices helloWorldServices;
    @GetMapping("/helloworld")
    public String createGreetings(){
        String salute = "Hello world";
        return helloWorldServices.createSalute();
    }

}
