package com.example.learningplatform.entity;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
@Entity @Getter @Setter @NoArgsConstructor
public class QuizSubmission {
    @Id @GeneratedValue private Long id;
    private int score;
    private LocalDateTime takenAt = LocalDateTime.now();
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "student_id")
    private User student;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "quiz_id")
    private Quiz quiz;
}
