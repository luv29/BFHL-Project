package com.bookmyshow.controller;

import com.bookmyshow.dto.request.LoginRequest;
import com.bookmyshow.dto.request.RegisterRequest;
import com.bookmyshow.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @RequestMapping("/register")
    public String register(
            @Valid @RequestBody RegisterRequest req
    ) {
        userService.register(
                req.name(),
                req.email(),
                req.password()
        );

        return "User registered successfully";
    }

    @RequestMapping("/login")
    public String login(
            @Valid @RequestBody LoginRequest req
    ) {
        userService.login(
                req.email(),
                req.password()
        );

        return "User logged in successfully";
    }
}
