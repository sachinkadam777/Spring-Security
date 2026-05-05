package com.spring.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @Autowired
    private UserService userService;

    @GetMapping("/hello")
    public String getHello(){
        return "user";
    }

    @GetMapping("/Goodby")
    public String getGoodby(){
        return "seeyou";
    }
}
