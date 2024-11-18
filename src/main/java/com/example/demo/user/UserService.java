package com.example.demo.user;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

    private List<User> users = new ArrayList<>();

    // Add some initial users
    public UserService() {
        users.add(new User("Alice"));
        users.add(new User("Bob"));
    }

    // Get all users
    public List<User> getUsers() {
        return users;
    }

    // Add a new user
    public User addUser(String username) {
        User newUser = new User(username);
        users.add(newUser);
        return newUser;
    }
}



/*@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    // Get the list of users
    @GetMapping
    public List<User> getAllUsers() {
        return userService.getUsers();
    }

    // Add a new user
    @PostMapping("/add")
    public User addUser(@RequestParam String username) {
        return userService.addUser(username);
    }
}*/