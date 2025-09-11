package com.studynest.demo.service;

import com.studynest.demo.model.User;
import com.studynest.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public User registerUser(User user) {
        if (userRepository.findByEnrollmentNumber(user.getEnrollmentNumber()) != null) {
            throw new RuntimeException("Enrollment number already exists");
        }

        if (userRepository.findByEmail(user.getEmail()) != null) {
            throw new RuntimeException("Email already exists");
        }

        // Password is already encoded in AuthController, don't encode again
        return userRepository.save(user);
    }

    public User findByEnrollmentNumber(String enrollmentNumber) {
        if (enrollmentNumber == null || enrollmentNumber.trim().isEmpty()) {
            return null;
        }
        return userRepository.findByEnrollmentNumber(enrollmentNumber.trim());
    }
    
    public User updateUser(User user) {
        if (user == null || user.getId() == null) {
            throw new RuntimeException("Invalid user data");
        }
        return userRepository.save(user);
    }
    
    public boolean validateUser(String enrollmentNumber, String rawPassword) {
        User user = findByEnrollmentNumber(enrollmentNumber);
        if (user == null) {
            return false;
        }
        return passwordEncoder.matches(rawPassword, user.getPassword());
    }
}