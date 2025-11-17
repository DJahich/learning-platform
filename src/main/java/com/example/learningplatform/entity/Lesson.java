package com.example.learningplatform.entity;
import jakarta.persistence.*;
import lombok.*;
import java.util.*;
@Entity @Getter @Setter @NoArgsConstructor
public class Lesson {
    @Id @GeneratedValue private Long id;
    private String title;
    private String content;
    private String videoUrl;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "module_id")
    private Module module;
    @OneToMany(mappedBy = "lesson", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<Assignment> assignments = new ArrayList<>();
}
