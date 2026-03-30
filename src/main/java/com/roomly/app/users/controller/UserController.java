package com.roomly.app.users.controller;

import com.roomly.app.users.dto.UserResponse;
import com.roomly.app.users.model.User;
import com.roomly.app.users.service.UserService;
import lombok.extern.log4j.Log4j2;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.management.RuntimeErrorException;

@RestController
@Log4j2
public class UserController {
    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/me")
    public UserResponse getCurrentUser(Authentication authentication) {
        User user = (User) authentication.getPrincipal();
        if (user == null) {
            throw new RuntimeErrorException(new Error("User not authenticated"));
        }
        String email = user.getEmail();
        return userService.getByEmail(email);
    }
}
