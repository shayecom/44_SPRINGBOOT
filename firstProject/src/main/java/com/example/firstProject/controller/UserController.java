package com.example.firstProject.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {
    // CRUD

    // Get all users
    @GetMapping("/read")
    public String read(@RequestParam(value = "name", required = false) String name, @RequestParam("age") int age) {
        return "user name: " + name + " age : " + age;
//        return "read";
    }

    // View full orders history
    @GetMapping("{userId}/orders")
    public String getOrders(@PathVariable String userId, @RequestParam(value = "page", defaultValue = "1") int page) {
        return "Requested page: " + page;
//        return "orders";
    }

    // View 1 order
    @GetMapping("{userId}/orders/{orderId}")
    public String getOrder(@PathVariable String userId, @PathVariable String orderId) {
        return "User: " + userId + ", Order: " + orderId;
    }

    // get 1 user
    @GetMapping("/read/{id}")
    public String readUser(@PathVariable Integer id) {
        return "read user " + id;
    }

    // Create user
    @PostMapping("/create")
    public String Create() {
        return "Create";
    }

    // Update user
    @PutMapping("/update")
    public String Update() {
        return "Update";
    }

    // Delete user
    @DeleteMapping("/delete")
    public String Delete() {
        return "Delete";
    }

}
