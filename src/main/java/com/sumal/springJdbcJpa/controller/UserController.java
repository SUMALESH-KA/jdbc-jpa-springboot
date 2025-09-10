package com.sumal.springJdbcJpa.controller;

import com.sumal.springJdbcJpa.model.UserProfile;
import com.sumal.springJdbcJpa.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody UserProfile user) {
        boolean created = userService.register(user);
        return created ? ResponseEntity.ok("User registered")
                : ResponseEntity.badRequest().body("Failed to register user");
    }

    @PostMapping("/login")
    public ResponseEntity<UserProfile> login(@RequestParam String email, @RequestParam String password) {
        UserProfile user = userService.login(email, password);
        return (user != null) ? ResponseEntity.ok(user)
                : ResponseEntity.status(401).build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserProfile> getUser(@PathVariable String id) {
        UserProfile user = userService.getUserById(id);
        return (user != null) ? ResponseEntity.ok(user)
                : ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<List<UserProfile>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }
}
