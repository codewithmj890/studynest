package com.studynest.demo.controller;

import com.studynest.demo.model.Lecture;
import com.studynest.demo.repository.LectureRepository;
import com.studynest.demo.security.CustomUserDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Controller
@RequiredArgsConstructor
public class LectureController {
    
    private final LectureRepository lectureRepository;
    private final String uploadDir = "uploads/lectures/";
    
@GetMapping("/lectures")
    public String lecturesPage(Model model, Authentication auth) {
        try {
            java.util.List<Lecture> lectures = lectureRepository.findAll();
            model.addAttribute("lectures", lectures);
            
            // Check if user is professor or admin
            boolean isProfessor = false;
            if (auth != null) {
                isProfessor = auth.getAuthorities().stream()
                    .anyMatch(a -> a.getAuthority().equals("ROLE_PROFESSOR") || a.getAuthority().equals("ROLE_ADMIN"));
            }
            model.addAttribute("isProfessor", isProfessor);
            
            return "lectures";
        } catch (Exception e) {
            System.err.println("Error loading lectures: " + e.getMessage());
            model.addAttribute("lectures", java.util.Collections.emptyList());
            model.addAttribute("isProfessor", false);
            return "lectures";
        }
    }
    

    
    @PostMapping("/lectures/upload")
    public String uploadLecture(@RequestParam("file") MultipartFile file,
                               @RequestParam("title") String title,
                               @RequestParam("description") String description,
                               Authentication auth) {
        
        try {
            if (file == null || file.isEmpty()) {
                return "redirect:/lectures?error=empty";
            }
            
            // Create upload directory
            File uploadDirFile = new File(uploadDir);
            if (!uploadDirFile.exists()) {
                boolean created = uploadDirFile.mkdirs();
                if (!created) {
                    return "redirect:/lectures?error=directory";
                }
            }
            
            // Save file
            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
            Path filePath = Paths.get(uploadDir, fileName);
            Files.write(filePath, file.getBytes());
            
            // Create lecture entity
            Lecture lecture = new Lecture();
            lecture.setTitle(title);
            lecture.setDescription(description);
            lecture.setFileName(fileName);
            lecture.setFilePath(filePath.toString());
            lecture.setSubject("General");
            lecture.setUrl("/uploads/lectures/" + fileName);
            
            if (auth != null && auth.getPrincipal() instanceof CustomUserDetails) {
                CustomUserDetails userDetails = (CustomUserDetails) auth.getPrincipal();
                lecture.setProfessorName(userDetails.getUser().getName());
            } else {
                return "redirect:/lectures?error=auth";
            }
            
            lectureRepository.save(lecture);
            return "redirect:/lectures?success=uploaded";
            
        } catch (java.io.IOException | org.springframework.dao.DataAccessException e) {
            return "redirect:/lectures?error=upload";
        }
    }
    

    
    @GetMapping("/lectures/delete/{id}")
    public String deleteLecture(@PathVariable Long id, Authentication auth) {
        try {
            Lecture lecture = lectureRepository.findById(id).orElse(null);
            if (lecture != null) {
                // Check ownership - only allow deletion by the professor who uploaded it or admin
                CustomUserDetails userDetails = (CustomUserDetails) auth.getPrincipal();
                String currentUserName = userDetails.getUser().getName();
                String userRole = userDetails.getUser().getRole();
                
                if (!"ADMIN".equals(userRole) && !lecture.getProfessorName().equals(currentUserName)) {
                    System.out.println("Access denied: " + currentUserName + " cannot delete lecture by " + lecture.getProfessorName());
                    return "redirect:/lectures?error=unauthorized";
                }
                
                // Delete file from filesystem
                File file = new File(lecture.getFilePath());
                if (file.exists()) {
                    file.delete();
                }
                // Delete from database
                lectureRepository.deleteById(id);
                System.out.println("Lecture deleted successfully by " + currentUserName);
            }
        } catch (org.springframework.dao.DataAccessException e) {
            System.err.println("Error deleting lecture: " + e.getMessage());
        }
        return "redirect:/lectures";
    }
    

}
