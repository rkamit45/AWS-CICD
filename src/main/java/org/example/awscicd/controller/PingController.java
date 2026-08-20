package org.example.awscicd.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

import java.util.HashMap;
import java.util.Map;


@RestController
@RequestMapping(path = "/")
@EnableWebMvc
public class PingController {

    @GetMapping
    public String HealthCheck(){
        return "OK";
    }

    @GetMapping("/ping")
    public Map<String, String> ping() {
        Map<String, String> pong = new HashMap<>();
        pong.put("pong", "Hello, World!");
        return pong;
    }

    @GetMapping("/welcome")
    public String greeting(){
        return "Hello Rohit, AWS cicd example working fine.";
    }
}
