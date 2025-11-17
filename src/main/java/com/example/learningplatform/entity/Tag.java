package com.example.learningplatform.entity;
import jakarta.persistence.*;
import lombok.*;
import java.util.*;
@Entity @Getter @Setter @NoArgsConstructor
public class Tag {
    @Id @GeneratedValue private Long id;
    @Column(unique = true) private String name;
    @ManyToMany(mappedBy = "tags")
    private Set<Course> courses = new HashSet<>();
}
