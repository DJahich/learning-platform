package com.example.learningplatform.entity;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.*;
@Entity @Getter @Setter @NoArgsConstructor
public class Assignment {
    @Id @GeneratedValue private Long id;
    private String title;
    private String description;
    private LocalDateTime dueDate;
    private Integer maxScore;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "lesson_id")
    private Lesson lesson;
    @OneToMany(mappedBy = "assignment", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<Submission> submissions = new ArrayList<>();
}
