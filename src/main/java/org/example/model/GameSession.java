package org.example.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "game_sessions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class GameSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "player_id")
    private Player player;

    private int levelNumber;
    private int scoreLevel1;   // score du niveau 1
    private int scoreLevel2;   // score du niveau 2
    private int scoreLevel3;   // score du niveau 3
    private LocalDateTime savedAt;

    @ElementCollection
    @CollectionTable(name = "session_items",
            joinColumns = @JoinColumn(name = "session_id"))
    @Column(name = "item_id")
    private List<Long> selectedItemIds;

    // Score total = somme des niveaux validés
    public int getTotalScore() {
        return scoreLevel1 + scoreLevel2 + scoreLevel3;
    }
}