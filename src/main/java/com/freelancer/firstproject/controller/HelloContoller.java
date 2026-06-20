package com.freelancer.firstproject.controller;


import com.freelancer.firstproject.service.UserServiceImpl;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloContoller {

    private final UserServiceImpl userService;

    public HelloContoller(UserServiceImpl userService) {
        this.userService = userService;
    }
}
