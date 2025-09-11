package com.studynest.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.studynest.demo.model.Test;
import com.studynest.demo.repository.TestRepository;

@Service
public class TestService {

    @Autowired
    private TestRepository testRepository;

    public Test saveTest(Test test) {
        return testRepository.save(test);
    }

    public Optional<Test> getTestById(Long id) {
        return testRepository.findById(id);
    }



    public List<Test> getAllTests() {
        return testRepository.findAll();
    }

    public void deleteTest(Long id) {
        testRepository.deleteById(id);
    }
}
