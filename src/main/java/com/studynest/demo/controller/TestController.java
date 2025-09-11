package com.studynest.demo.controller;

import com.studynest.demo.model.Test;
import com.studynest.demo.model.Question;
import com.studynest.demo.repository.TestRepository;
import com.studynest.demo.security.CustomUserDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class TestController {
    
    private final TestRepository testRepository;

    @GetMapping("/tests")
    public String testsPage(Model model) {
        List<Test> tests = testRepository.findAll();
        System.out.println("Found " + tests.size() + " tests in database");
        for (Test test : tests) {
            System.out.println("Test: " + test.getTitle() + " by " + test.getProfessorName());
        }
        model.addAttribute("tests", tests);
        return "tests";
    }
    
    @PostMapping("/tests/create")
    public String createTest(@RequestParam("title") String title,
                            @RequestParam("description") String description,
                            @RequestParam("duration") Integer duration,
                            @RequestParam("questions") List<String> questions,
                            @RequestParam("optionsA") List<String> optionsA,
                            @RequestParam("optionsB") List<String> optionsB,
                            @RequestParam("optionsC") List<String> optionsC,
                            @RequestParam("optionsD") List<String> optionsD,
                            @RequestParam("correctAnswers") List<String> correctAnswers,
                            Authentication auth) {
        
        try {
            System.out.println("Creating test: " + title);
            System.out.println("Questions count: " + questions.size());
            
            Test test = new Test();
            test.setTitle(title);
            test.setDescription(description);
            test.setDuration(duration);
            CustomUserDetails userDetails = (CustomUserDetails) auth.getPrincipal();
        test.setProfessorName(userDetails.getUser().getName());
            
            List<Question> questionList = new ArrayList<>();
            for (int i = 0; i < questions.size(); i++) {
                Question question = new Question();
                question.setQuestionText(questions.get(i));
                question.setOptionA(optionsA.get(i));
                question.setOptionB(optionsB.get(i));
                question.setOptionC(optionsC.get(i));
                question.setOptionD(optionsD.get(i));
                question.setCorrectAnswer(correctAnswers.get(i));
                question.setTest(test);
                // Explicitly set options_json field
                question.setOptionsJson("{\"A\":\"" + optionsA.get(i) + "\",\"B\":\"" + optionsB.get(i) + "\",\"C\":\"" + optionsC.get(i) + "\",\"D\":\"" + optionsD.get(i) + "\"}");
                questionList.add(question);
            }
            
            test.setQuestions(questionList);
            testRepository.save(test);
            System.out.println("Test saved successfully!");
            
        } catch (Exception e) {
            System.err.println("Error creating test: " + e.getMessage());
        }
        
        return "redirect:/tests";
    }
    
    @GetMapping("/tests/delete/{id}")
    public String deleteTest(@PathVariable Long id) {
        testRepository.deleteById(id);
        return "redirect:/tests";
    }
}
