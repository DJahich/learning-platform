package com.example.learningplatform.repository;
import com.example.learningplatform.entity.Course;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface CourseRepository extends JpaRepository<Course, Long> {
    @EntityGraph(attributePaths = {"modules", "modules.lessons", "modules.quiz"})
    Optional<Course> findWithStructureById(Long id);
}
