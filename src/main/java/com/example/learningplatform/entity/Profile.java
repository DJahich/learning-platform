package com.example.learningplatform.entity;
import jakarta.persistence.*;
import lombok.*;
@Entity @Getter @Setter @NoArgsConstructor
public class Profile {
    @Id private Long id;
    @OneToOne(fetch = FetchType.LAZY) @MapsId @JoinColumn(name = "id")
    private User user;
    private String bio;
    private String avatarUrl;
}
