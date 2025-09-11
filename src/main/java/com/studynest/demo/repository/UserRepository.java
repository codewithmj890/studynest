package com.studynest.demo.repository;

import com.studynest.demo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    User findByEnrollmentNumber(String enrollmentNumber);
    User findByEmail(String email);
}