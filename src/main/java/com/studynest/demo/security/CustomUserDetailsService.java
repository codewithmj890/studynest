package com.studynest.demo.security;

import com.studynest.demo.model.User;
import com.studynest.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 * Custom UserDetailsService implementation that loads user-specific data
 * during authentication using enrollment number as the username.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String enrollmentNumber) throws UsernameNotFoundException {
        if (enrollmentNumber == null || enrollmentNumber.trim().isEmpty()) {
            throw new UsernameNotFoundException("Enrollment number cannot be empty");
        }

        log.debug("Loading user by enrollment number: {}", enrollmentNumber);
        
        User user = userRepository.findByEnrollmentNumber(enrollmentNumber.trim());
        if (user == null) {
            throw new UsernameNotFoundException("User not found with enrollment number: " + enrollmentNumber);
        }
        
        log.debug("Successfully loaded user: {}", user.getName());
        return new CustomUserDetails(user);
    }
}
