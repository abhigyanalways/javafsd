package com.tcs.api_gateway.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Public {

    @GetMapping("/test")
    public String test(){
        return "hello from api endpoint";
    }
}
