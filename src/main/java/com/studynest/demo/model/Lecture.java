package com.studynest.demo.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "lectures")
public class Lecture {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String title;
    
    @Column(columnDefinition = "TEXT")
    private String description;
    
    @Column(nullable = false)
    private String fileName;
    
    @Column(nullable = false)
    private String filePath;
    
    @Column(nullable = false)
    private String professorName;
    
    @Column(nullable = false, columnDefinition = "VARCHAR(255) DEFAULT 'General'")
    private String subject = "General";
    
    @Column(nullable = true)
    private String url;
    
    @Column(nullable = false)
    private LocalDateTime uploadedAt = LocalDateTime.now();
}