package com.example.learningplatform.controller;
import com.example.learningplatform.entity.Course;
import com.example.learningplatform.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/courses")
@RequiredArgsConstructor
public class CourseController {
    private final CourseService courseService;

    @PostMapping
    public Course create(@RequestBody Course course) {
        return courseService.create(course);
    }

    @GetMapping("/{id}/full")
    public Course getFull(@PathVariable Long id) {
        return courseService.getWithStructure(id);
    }
}
