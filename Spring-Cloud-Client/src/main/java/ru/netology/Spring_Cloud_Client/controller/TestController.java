package ru.netology.Spring_Cloud_Client.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
public class TestController {

    @GetMapping("/hello")
    public String hello(){
        return "Hello from app";
    }

    @Value("${active.profiles}")
    private String fromConfiguration;

    @GetMapping
    public String get(){
        return fromConfiguration;
    }




}
