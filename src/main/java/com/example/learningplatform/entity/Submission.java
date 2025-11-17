package com.example.learningplatform.entity;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
@Entity @Getter @Setter @NoArgsConstructor
public class Submission {
    @Id @GeneratedValue private Long id;
    private String content;
    private LocalDateTime submittedAt = LocalDateTime.now();
    private Integer score;
    private String feedback;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "student_id")
    private User student;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "assignment_id")
    private Assignment assignment;
}
