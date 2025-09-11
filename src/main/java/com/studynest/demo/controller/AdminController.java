package com.studynest.demo.controller;

import org.springframework.dao.DataAccessException;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.studynest.demo.model.User;
import com.studynest.demo.repository.UserRepository;
import com.studynest.demo.util.SecurityUtils;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Controller
@RequiredArgsConstructor
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
@Slf4j

public class AdminController {

    private final UserRepository userRepository;

    // This method is secure - protected by @PreAuthorize("hasRole('ADMIN')")
    // No user input is processed here, only displaying data
    @GetMapping
    public String adminPanel(Model model) {
        try {
            model.addAttribute("users", userRepository.findAll());
        } catch (DataAccessException e) {
            log.error("Error fetching users: {}", e.getMessage());
            model.addAttribute("users", java.util.Collections.emptyList());
            model.addAttribute("error", "Failed to load users");
        }
        return "admin";
    }

    @PostMapping("/delete/{id}")
    public String deleteUser(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        if (id == null || id <= 0) {
            redirectAttributes.addFlashAttribute("error", "Invalid user ID");
            return "redirect:/admin";
        }

        try {
            if (userRepository.existsById(id)) {
                userRepository.deleteById(id);
                redirectAttributes.addFlashAttribute("success", "User deleted successfully");
            } else {
                redirectAttributes.addFlashAttribute("error", "User not found");
            }
        } catch (DataAccessException e) {
            log.error("Error deleting user with id {}: {}", id, e.getMessage());
            redirectAttributes.addFlashAttribute("error", "Failed to delete user");
        } catch (Exception e) {
            log.error("Unexpected error deleting user {}: {}", id, e.getMessage());
            redirectAttributes.addFlashAttribute("error", "An unexpected error occurred");
        }
        return "redirect:/admin";
    }

    @PostMapping("/role/{id}")
    public String updateRole(@PathVariable Long id, @RequestParam String role, RedirectAttributes redirectAttributes) {
        if (id == null || id <= 0) {
            redirectAttributes.addFlashAttribute("error", "Invalid user ID");
            return "redirect:/admin";
        }

        if (role == null || role.trim().isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Role cannot be empty");
            return "redirect:/admin";
        }

        String sanitizedRole = SecurityUtils.sanitizeInput(role.trim());

        try {
            if (!SecurityUtils.isValidRole(sanitizedRole)) {
                redirectAttributes.addFlashAttribute("error", "Invalid role");
                return "redirect:/admin";
            }

            User user = userRepository.findById(id).orElse(null);
            if (user != null) {
                user.setRole(sanitizedRole.toUpperCase(java.util.Locale.ROOT));
                userRepository.save(user);
                redirectAttributes.addFlashAttribute("success", "Role updated successfully");
            } else {
                redirectAttributes.addFlashAttribute("error", "User not found");
            }
        } catch (DataAccessException e) {
            log.error("Error updating role for user {}: {}", id, e.getMessage());
            redirectAttributes.addFlashAttribute("error", "Failed to update role");
        } catch (Exception e) {
            log.error("Unexpected error updating role for user {}: {}", id, e.getMessage());
            redirectAttributes.addFlashAttribute("error", "An unexpected error occurred");
        }
        return "redirect:/admin";
    }
}
