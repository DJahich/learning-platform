package com.example.learningplatform;

import com.example.learningplatform.entity.*;
import com.example.learningplatform.repository.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@Transactional
class IntegrationTest {

    @Autowired private UserRepository userRepository;
    @Autowired private CourseRepository courseRepository;
    @Autowired private ModuleRepository moduleRepository;
    @Autowired private LessonRepository lessonRepository;
    @Autowired private AssignmentRepository assignmentRepository;
    @Autowired private SubmissionRepository submissionRepository;

    @Test
    void fullFlowWorks() {
        User teacher = new User();
        teacher.setEmail("teacher@example.com");
        teacher.setPassword("pass");
        teacher.setName("Teacher");
        teacher.setRole(com.example.learningplatform.entity.Role.TEACHER);

        User student = new User();
        student.setEmail("student@example.com");
        student.setPassword("pass");
        student.setName("Student");
        student.setRole(com.example.learningplatform.entity.Role.STUDENT);

        userRepository.saveAll(java.util.List.of(teacher, student));

        Course course = new Course();
        course.setTitle("Spring Boot Course");
        course.setTeacher(teacher);
        course = courseRepository.save(course);

        com.example.learningplatform.entity.Module module = new com.example.learningplatform.entity.Module();
        module.setCourse(course);
        module.setTitle("Module 1");
        module.setOrderIndex(1);
        moduleRepository.save(module);

        Lesson lesson = new Lesson();
        lesson.setModule(module);
        lesson.setTitle("Lesson 1");
        lessonRepository.save(lesson);

        Assignment assignment = new Assignment();
        assignment.setLesson(lesson);
        assignment.setTitle("Homework");
        assignment.setDescription("Do it");
        assignmentRepository.save(assignment);

        Submission submission = new Submission();
        submission.setStudent(student);
        submission.setAssignment(assignment);
        submission.setContent("My solution");
        submissionRepository.save(submission);

        assertEquals(1, submissionRepository.findAll().size());
    }
}
