package com.studynest.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.studynest.demo.model.Result;
import com.studynest.demo.repository.ResultRepository;

@Service
public class ResultService {

    @Autowired
    private ResultRepository resultRepository;

    // Save or update result
    public Result saveResult(Result result) {
        return resultRepository.save(result);
    }

    // Get result by ID
    public Optional<Result> getResultById(Long id) {
        return resultRepository.findById(id);
    }

    // Get all results
    public List<Result> getAllResults() {
        return resultRepository.findAll();
    }

    // Delete result
    public void deleteResult(Long id) {
        resultRepository.deleteById(id);
    }
}
