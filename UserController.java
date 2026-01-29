package com.example.springDay17.controller;
import com.example.springDay17.entity.User;
import com.example.springDay17.service.UserService;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/users")
public class UserController {
        private final UserService service;

        public UserController(UserService service) {
            this.service = service;
        }

        @GetMapping("/{id}")
        public User getUser(@PathVariable Long id) {
            return service.getUserById(id);
        }

        @PutMapping
        public User updateUser(@RequestBody User user) {
            return service.updateUser(user);
        }

        @DeleteMapping("/{id}")
        public String deleteUser(@PathVariable Long id) {
            service.deleteUser(id);
            return "User deleted and cache evicted";
        }
}

