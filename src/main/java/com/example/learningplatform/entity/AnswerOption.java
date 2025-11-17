package com.example.learningplatform.entity;
import jakarta.persistence.*;
import lombok.*;
@Entity @Getter @Setter @NoArgsConstructor
public class AnswerOption {
    @Id @GeneratedValue private Long id;
    private String text;
    private boolean correct;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "question_id")
    private Question question;
}
