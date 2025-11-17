package com.example.learningplatform;

import com.example.learningplatform.entity.Course;
import com.example.learningplatform.repository.CourseRepository;
import com.example.learningplatform.repository.ModuleRepository;
import jakarta.persistence.EntityManager;
import org.hibernate.LazyInitializationException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
class LazyLoadingTest {

    @Autowired CourseRepository courseRepository;
    @Autowired ModuleRepository moduleRepository;
    @Autowired EntityManager entityManager;

    @Test
    void lazyLoadingThrowsException() {
        Course course = new Course();
        course.setTitle("Test Course");
        course = courseRepository.save(course);

        com.example.learningplatform.entity.Module module = new com.example.learningplatform.entity.Module();
        module.setCourse(course);
        module.setTitle("Module 1");
        moduleRepository.save(module);

        entityManager.flush();
        entityManager.clear();

        Course found = courseRepository.findById(course.getId()).orElseThrow();
        assertThrows(LazyInitializationException.class, () -> found.getModules().size());
    }
}
