// com/klu/controller/AuthController.java
package com.klu ;

import com.klu.User;
import com.klu.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api")
public class AuthController {

    @Autowired
    private UserRepository userRepo;

    @PostMapping("/signup")
    public String signup(@RequestBody User user) {
        if (userRepo.findByEmail(user.getEmail()) != null) {
            return "Email already registered";
        }
        userRepo.save(user);
        return "Signup successful";
    }

    @PostMapping("/login")
    public boolean login(@RequestBody User user) {
        User existing = userRepo.findByEmail(user.getEmail());
        return existing != null && existing.getPassword().equals(user.getPassword());
    }
}
