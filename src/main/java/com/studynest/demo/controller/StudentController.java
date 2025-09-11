package com.studynest.demo.controller;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.studynest.demo.model.Lecture;
import com.studynest.demo.model.Question;
import com.studynest.demo.model.Result;
import com.studynest.demo.model.Test;
import com.studynest.demo.repository.LectureRepository;
import com.studynest.demo.repository.ResultRepository;
import com.studynest.demo.repository.TestRepository;
import com.studynest.demo.security.CustomUserDetails;

import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/student")
@RequiredArgsConstructor
public class StudentController {

    private final TestRepository testRepository;
    private final LectureRepository lectureRepository;
    private final ResultRepository resultRepository;

    @GetMapping("/dashboard")
    public String studentDashboard(Model model, Authentication auth) {
        CustomUserDetails userDetails = (CustomUserDetails) auth.getPrincipal();
        String studentName = userDetails.getUser().getName();
        String enrollmentNumber = userDetails.getUser().getEnrollmentNumber();

        // Get available tests
        List<Test> availableTests = testRepository.findAll();

        // Get available lectures
        List<Lecture> availableLectures = lectureRepository.findAll();

        // Get student's results
        List<Result> studentResults = resultRepository.findByStudentEnrollmentNumber(enrollmentNumber);

        model.addAttribute("studentName", studentName);
        model.addAttribute("enrollmentNumber", enrollmentNumber);
        model.addAttribute("availableTests", availableTests);
        model.addAttribute("availableLectures", availableLectures);
        model.addAttribute("studentResults", studentResults);
        model.addAttribute("totalTests", availableTests.size());
        model.addAttribute("completedTests", studentResults.size());

        // Calculate statistics
        int averagePercentage = 0;
        int highestScore = 0;
        int lowestScore = 0;
        int passedTests = 0;
        int failedTests = 0;

        if (!studentResults.isEmpty()) {
            int totalScore = studentResults.stream().mapToInt(Result::getScore).sum();
            int totalQuestions = studentResults.stream().mapToInt(Result::getTotalQuestions).sum();
            averagePercentage = (int) Math.round((totalScore * 100.0) / totalQuestions);

            // Find highest and lowest percentage
            highestScore = studentResults.stream()
                    .mapToInt(r -> (int) Math.round((r.getScore() * 100.0) / r.getTotalQuestions()))
                    .max().orElse(0);
            lowestScore = studentResults.stream()
                    .mapToInt(r -> (int) Math.round((r.getScore() * 100.0) / r.getTotalQuestions()))
                    .min().orElse(0);

            // Count passed/failed tests (60% pass threshold)
            passedTests = (int) studentResults.stream()
                    .filter(r -> (r.getScore() * 100.0 / r.getTotalQuestions()) >= 60)
                    .count();
            failedTests = studentResults.size() - passedTests;
        }

        model.addAttribute("averagePercentage", averagePercentage);
        model.addAttribute("highestScore", highestScore);
        model.addAttribute("lowestScore", lowestScore);
        model.addAttribute("passedTests", passedTests);
        model.addAttribute("failedTests", failedTests);

        return "student/dashboard";
    }

    @GetMapping("/test/{id}")
    public String takeTest(@PathVariable Long id, Model model, Authentication auth) {
        Optional<Test> testOpt = testRepository.findById(id);
        if (testOpt.isEmpty()) {
            return "redirect:/student/dashboard";
        }

        Test test = testOpt.get();
        CustomUserDetails userDetails = (CustomUserDetails) auth.getPrincipal();

        // Check if student already took this test
        List<Result> existingResults = resultRepository.findByStudentEnrollmentNumberAndTest(
                userDetails.getUser().getEnrollmentNumber(), test);

        if (!existingResults.isEmpty()) {
            return "redirect:/student/dashboard?error=already-taken";
        }

        model.addAttribute("test", test);
        model.addAttribute("questions", test.getQuestions());
        return "student/take-test";
    }

    @PostMapping("/test/{id}/submit")
    public String submitTest(@PathVariable Long id,
            @RequestParam List<String> answers,
            Authentication auth) {

        Optional<Test> testOpt = testRepository.findById(id);
        if (testOpt.isEmpty()) {
            return "redirect:/student/dashboard";
        }

        Test test = testOpt.get();
        CustomUserDetails userDetails = (CustomUserDetails) auth.getPrincipal();
        List<Question> questions = test.getQuestions();

        int score = 0;
        for (int i = 0; i < questions.size() && i < answers.size(); i++) {
            if (questions.get(i).getCorrectAnswer().equals(answers.get(i))) {
                score++;
            }
        }

        Result result = new Result();
        result.setStudentName(userDetails.getUser().getName());
        result.setStudentEnrollmentNumber(userDetails.getUser().getEnrollmentNumber());
        result.setTest(test);
        result.setTestTitle(test.getTitle());
        result.setScore(score);
        result.setTotalQuestions(questions.size());
        result.setCompletedAt(LocalDateTime.now());

        Result savedResult = resultRepository.save(result);

        return "redirect:/student/test-result/" + savedResult.getId();
    }

    @GetMapping("/lectures")
    public String studentLectures(Model model) {
        List<Lecture> lectures = lectureRepository.findAll();
        model.addAttribute("lectures", lectures);
        return "student/lectures";
    }

    @GetMapping("/lecture/{id}/watch") // Video player route
    public String watchLecture(@PathVariable Long id, Model model) {
        Optional<Lecture> lectureOpt = lectureRepository.findById(id);
        if (lectureOpt.isEmpty()) {
            return "redirect:/student/lectures";
        }

        Lecture lecture = lectureOpt.get();
        model.addAttribute("lecture", lecture);
        return "student/video-player";
    }

    @GetMapping("/tests")
    public String studentTests(Model model) {
        List<Test> tests = testRepository.findAll();
        model.addAttribute("tests", tests);
        return "student/tests";
    }

    @GetMapping("/results")
    public String studentResults(Model model, Authentication auth) {
        CustomUserDetails userDetails = (CustomUserDetails) auth.getPrincipal();
        List<Result> results = resultRepository.findByStudentEnrollmentNumber(
                userDetails.getUser().getEnrollmentNumber());
        model.addAttribute("results", results);
        return "student/results";
    }

    @GetMapping("/test-result/{id}")
    public String viewTestResult(@PathVariable Long id, Model model, Authentication auth) {
        Optional<Result> resultOpt = resultRepository.findById(id);
        if (resultOpt.isEmpty()) {
            return "redirect:/student/dashboard";
        }

        Result result = resultOpt.get();
        CustomUserDetails userDetails = (CustomUserDetails) auth.getPrincipal();

        // Verify this result belongs to the current student
        if (!result.getStudentEnrollmentNumber().equals(userDetails.getUser().getEnrollmentNumber())) {
            return "redirect:/student/dashboard";
        }

        model.addAttribute("result", result);
        return "student/test-result";
    }
}
