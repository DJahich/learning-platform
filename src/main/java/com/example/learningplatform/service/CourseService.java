package com.example.learningplatform.service;
import com.example.learningplatform.entity.Course;
import com.example.learningplatform.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service @RequiredArgsConstructor
public class CourseService {
    private final CourseRepository courseRepository;

    @Transactional
    public Course create(Course course) {
        return courseRepository.save(course);
    }

    @Transactional(readOnly = true)
    public Course getWithStructure(Long id) {
        return courseRepository.findWithStructureById(id).orElseThrow();
    }
}
