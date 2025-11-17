package com.example.learningplatform.entity;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
@Entity @Getter @Setter @NoArgsConstructor
public class Enrollment {
    @Id @GeneratedValue private Long id;
    private LocalDateTime enrolledAt = LocalDateTime.now();
    @Enumerated(EnumType.STRING) private EnrollmentStatus status = EnrollmentStatus.ACTIVE;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "student_id")
    private User student;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "course_id")
    private Course course;
}
enum EnrollmentStatus { ACTIVE, COMPLETED, DROPPED }
