package com.studynest.demo.controller;

import com.studynest.demo.model.User;
import com.studynest.demo.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final BCryptPasswordEncoder passwordEncoder;

    @GetMapping("/login")
    public String loginPage(Model model) {
        model.addAttribute("title", "Login - StudyNest");
        return "login";
    }

    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("title", "Register - StudyNest");
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(
            @RequestParam String enrollmentNumber,
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String password,
            @RequestParam String role,
            Model model) {

        try {
            // Validate input fields
            if (enrollmentNumber == null || enrollmentNumber.trim().isEmpty()
                    || name == null || name.trim().isEmpty()
                    || email == null || email.trim().isEmpty()
                    || password == null || password.trim().isEmpty()
                    || role == null || role.trim().isEmpty()) {
                model.addAttribute("error", "All fields are required!");
                return "register";
            }

            // Validate password strength
            if (password.length() < 6) {
                model.addAttribute("error", "Password must be at least 6 characters long.");
                return "register";
            }

            // Check if user already exists
            if (userService.findByEnrollmentNumber(enrollmentNumber.trim()) != null) {
                model.addAttribute("error", "User already exists with this enrollment number.");
                return "register";
            }

            // Create and save user
            User user = new User();
            user.setEnrollmentNumber(enrollmentNumber.trim());
            user.setName(name.trim());
            user.setEmail(email.trim().toLowerCase());
            user.setPassword(passwordEncoder.encode(password.trim()));
            user.setRole(role.trim().toUpperCase());

            User savedUser = userService.registerUser(user);
            
            if (savedUser != null) {
                return "redirect:/login?registered";
            } else {
                model.addAttribute("error", "Registration failed. Please try again.");
                return "register";
            }
            
        } catch (Exception e) {
            model.addAttribute("error", "Registration failed: " + e.getMessage());
            return "register";
        }
    }

    @GetMapping("/make-admin")
    public String makeAdmin(@RequestParam String enrollment) {
        try {
            User user = userService.findByEnrollmentNumber(enrollment);
            if (user != null) {
                user.setRole("ADMIN");
                userService.updateUser(user);
                return "redirect:/login?admin=created";
            }
            return "redirect:/login?error=notfound";
        } catch (Exception e) {
            return "redirect:/login?error=failed";
        }
    }

    @GetMapping("/admin-access")
    public String adminAccess() {
        return "admin-access";
    }
}