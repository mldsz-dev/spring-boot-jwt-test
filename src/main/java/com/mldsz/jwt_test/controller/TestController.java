package com.mldsz.jwt_test.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api")
public class TestController {
    @GetMapping("/hello")
    public String hello(HttpServletRequest request) {
        String user = (String) request.getAttribute("user");
        return "Hello, " + user + "!";
    }

    @GetMapping("/admin")
    public String admin(HttpServletRequest request) {
        String user = (String) request.getAttribute("user");
        if (!"admin".equals(user)) {
            return "Access denied";
        }
        return "Welcome admin!";
    }
}
