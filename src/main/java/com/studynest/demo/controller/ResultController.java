package com.studynest.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.*;

@Controller
public class ResultController {
    @GetMapping("/results")
    public String resultsPage(Model model) {
        model.addAttribute("title", "Results - StudyNest");

        // Dummy ranking data
        List<Map<String, Object>> rankings = new ArrayList<>();

        Map<String, Object> s1 = new HashMap<>();
        s1.put("name", "Amit");
        s1.put("marks", 95);

        Map<String, Object> s2 = new HashMap<>();
        s2.put("name", "Priya");
        s2.put("marks", 89);

        Map<String, Object> s3 = new HashMap<>();
        s3.put("name", "Rahul");
        s3.put("marks", 76);

        rankings.add(s1);
        rankings.add(s2);
        rankings.add(s3);

        model.addAttribute("rankings", rankings);

        return "results"; // results.html
    }
    
}
