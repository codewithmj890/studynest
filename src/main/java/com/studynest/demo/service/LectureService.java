package com.studynest.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.studynest.demo.model.Lecture;
import com.studynest.demo.repository.LectureRepository;

@Service
public class LectureService {

    private final LectureRepository lectureRepository;
    
    public LectureService(LectureRepository lectureRepository) {
        this.lectureRepository = lectureRepository;
    }

    // Save or update lecture
    public Lecture saveLecture(Lecture lecture) {
        return lectureRepository.save(lecture);
    }

    // Get lecture by ID
    public Optional<Lecture> getLectureById(Long id) {
        return lectureRepository.findById(id);
    }

    // Get all lectures
    public List<Lecture> getAllLectures() {
        return lectureRepository.findAll();
    }

    // Get lectures by professor
    public List<Lecture> getLecturesByProfessor(String professorName) {
        return lectureRepository.findByProfessorName(professorName);
    }

    // Delete lecture
    public void deleteLecture(Long id) {
        lectureRepository.deleteById(id);
    }
}
