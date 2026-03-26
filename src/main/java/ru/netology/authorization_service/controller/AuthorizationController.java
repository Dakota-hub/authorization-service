package ru.netology.authorization_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.netology.authorization_service.AuthUser;
import ru.netology.authorization_service.exception.InvalidCredentials;
import ru.netology.authorization_service.model.Authorities;
import ru.netology.authorization_service.model.User;
import ru.netology.authorization_service.service.AuthorizationService;

import java.util.List;

@RestController
@Validated
public class AuthorizationController {

    private final AuthorizationService service;

    @Autowired
    public AuthorizationController(AuthorizationService service) {
        this.service = service;
    }

    @GetMapping("/authorize")
    public List<Authorities> getAuthorities(@AuthUser User user) {
        if (user.getUser() == null || user.getUser().isEmpty()) {
            throw new InvalidCredentials("User name is required");
        }
        if (user.getPassword() == null || user.getPassword().isEmpty()) {
            throw new InvalidCredentials("Password is required");
        }
        return service.getAuthorities(user);
    }
}