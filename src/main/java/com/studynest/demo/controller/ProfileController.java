package com.studynest.demo.controller;

import com.studynest.demo.model.User;
import com.studynest.demo.repository.UserRepository;
import com.studynest.demo.security.CustomUserDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class ProfileController {
    
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    
    @GetMapping("/profile")
    public String profilePage(Model model, Authentication auth) {
        CustomUserDetails userDetails = (CustomUserDetails) auth.getPrincipal();
        model.addAttribute("user", userDetails.getUser());
        return "profile";
    }
    
    @PostMapping("/profile/update-name")
    public String updateName(@RequestParam String name, Authentication auth) {
        CustomUserDetails userDetails = (CustomUserDetails) auth.getPrincipal();
        User user = userDetails.getUser();
        user.setName(name);
        userRepository.save(user);
        return "redirect:/profile?success=name";
    }
    
    @PostMapping("/profile/update-password")
    public String updatePassword(@RequestParam String currentPassword,
                               @RequestParam String newPassword,
                               Authentication auth) {
        CustomUserDetails userDetails = (CustomUserDetails) auth.getPrincipal();
        User user = userDetails.getUser();
        
        if (!passwordEncoder.matches(currentPassword, user.getPassword())) {
            return "redirect:/profile?error=password";
        }
        
        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
        return "redirect:/profile?success=password";
    }
}