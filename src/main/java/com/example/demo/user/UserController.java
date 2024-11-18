
package com.example.demo.user;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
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
}


/*@RestController
public class UserController {
    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Endpoint to fetch users
    @GetMapping("/users")
    public List<User> getUsers() {
        return userService.getAllUsers();
    }
}
*/