package com.example.learningplatform.entity;
import jakarta.persistence.*;
import lombok.*;
import java.util.*;
@Entity @Getter @Setter @NoArgsConstructor
public class Question {
    @Id @GeneratedValue private Long id;
    private String text;
    @Enumerated(EnumType.STRING) private QuestionType type = QuestionType.SINGLE_CHOICE;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "quiz_id")
    private Quiz quiz;
    @OneToMany(mappedBy = "question", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<AnswerOption> options = new ArrayList<>();
}
enum QuestionType { SINGLE_CHOICE, MULTIPLE_CHOICE, TEXT }
