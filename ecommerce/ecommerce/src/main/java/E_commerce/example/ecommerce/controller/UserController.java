package E_commerce.example.ecommerce.controller;

import E_commerce.example.ecommerce.dto.LoginRequest;
import E_commerce.example.ecommerce.dto.LoginResponse;
import E_commerce.example.ecommerce.dto.RegisterRequest;
import E_commerce.example.ecommerce.dto.UserResponse;
import E_commerce.example.ecommerce.entity.User;
import E_commerce.example.ecommerce.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    // Register
    @PostMapping("/register")
    public UserResponse registerUser(@RequestBody RegisterRequest request) {
        return userService.registerUser(request);
    }

    // Login
    @PostMapping("/login")
    public LoginResponse loginUser(@RequestBody LoginRequest request) {
        return userService.loginUser(request);
    }

    // Get All Users
    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    // Get User By Email
    @GetMapping("/email/{email}")
    public User getUserByEmail(@PathVariable String email) {
        return userService.getUserByEmail(email);
    }
    @GetMapping("/test")
    public String test() {
        return "Working";
    }

    // Make Admin
    @PutMapping("/make-admin/{email}")
    public String makeAdmin(@PathVariable String email) {

        User user = userService.getUserByEmail(email);

        if (user == null) {
            return "User not found";
        }

        user.setRole("ADMIN");
        userService.save(user);

        return "User is now ADMIN";
    }
}