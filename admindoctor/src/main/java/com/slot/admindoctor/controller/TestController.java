package com.slot.admindoctor.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/any-endpoint")
    public String test() {
        return "Hello from AdminDoctor via Gateway";
    }
}
