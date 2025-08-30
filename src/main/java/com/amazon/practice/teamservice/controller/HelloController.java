package com.amazon.practice.teamservice.controller;

import com.amazon.practice.sharedlib.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping("/v1/health")
    public String health() {
        return "OK";
    }

    @GetMapping("/v1/hello")
    public String hello() {
        return StringUtils.shout("hello from team-service");
    }
}
