package com.irctc.irctc_api.controller;

import com.irctc.irctc_api.dto.UserResponseDto;
import com.irctc.irctc_api.entity.User;
import com.irctc.irctc_api.service.UserService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/users")
    public Page<User> getAllUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy) {

        return userService.getAllUsers(
                page,
                size,
                sortBy
        );
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/users")
    public User saveUser(
            @Valid @RequestBody User user) {

        return userService.saveUser(user);
    }

    @GetMapping("/users/{id}")
    public ResponseEntity<User> getUserById(
            @PathVariable int id) {

        User user = userService.getUserById(id);

        return ResponseEntity.ok(user);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/users/{id}")
    public String deleteUser(
            @PathVariable int id) {

        userService.deleteUser(id);

        return "User deleted successfully";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/users/{id}")
    public User updateUser(
            @PathVariable int id,
            @RequestBody User user) {

        return userService.updateUser(id, user);
    }

    @GetMapping("/users/dto/{id}")
    public UserResponseDto getUserDtoById(
            @PathVariable int id) {

        return userService.getUserDtoById(id);
    }
}