package com.studynest.demo.repository;

import com.studynest.demo.model.Result;
import com.studynest.demo.model.Test;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ResultRepository extends JpaRepository<Result, Long> {

    // Find results of a student
    List<Result> findByStudentId(Long studentId);
    
    // Find results by student enrollment number
    List<Result> findByStudentEnrollmentNumber(String enrollmentNumber);
    
    // Find results by student enrollment number and test
    List<Result> findByStudentEnrollmentNumberAndTest(String enrollmentNumber, Test test);

    // Find all results of a test
    List<Result> findByTestId(Long testId);
}
