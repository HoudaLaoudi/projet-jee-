package org.example.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "players")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Player {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String name;
    private String password;
    private String avatarPath;  // ex: "avatars/avatar1.png"
    private int totalScore;
    private int currentLevel;
    private int bestScoreLevel1;
    private int bestScoreLevel2;
    private int bestScoreLevel3;
}