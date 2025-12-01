package com.example.messageapi.controller;

import com.example.messageapi.model.User;
import com.example.messageapi.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/{index}")
    public ResponseEntity<User> getUserById(@PathVariable Integer index) {
        Optional<User> user = userService.getUserById(index);
        return user.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<User> addUser(@RequestBody User user) {
        User created = userService.addUser(user.getName(), user.getAge());
        return ResponseEntity.accepted().body(created);
    }

    @DeleteMapping("/{index}")
    public ResponseEntity<Void> deleteUser(@PathVariable Integer index) {
        userService.deleteUser(index);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{index}")
    public ResponseEntity<User> updateUser(
            @PathVariable Integer index,
            @RequestBody User user) {
        User updated = userService.updateUser(index, user.getName(), user.getAge());
        return updated != null ? ResponseEntity.accepted().body(updated)
                : ResponseEntity.notFound().build();
    }
}
