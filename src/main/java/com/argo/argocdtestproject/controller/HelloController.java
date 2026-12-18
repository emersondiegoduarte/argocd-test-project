package com.argo.argocdtestproject.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    private final String ownerName;

    public HelloController(@Value("${app.owner-name}") String ownerName) {
        this.ownerName = ownerName;
    }

    @GetMapping("/hello")
    public String hello() {
        return "Olá, " + ownerName + "!";
    }

    @GetMapping("/hello2")
    public String hello2() {
        return "Olá, " + ownerName + " @";
    }

    @GetMapping("/hello3")
    public String hello3() {
        return "Olá, " + ownerName + " @! + Mel";
    }
}
