package org.example.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "items")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private int weight;

    @Column(name = "item_value")
    private int value;

    private String category;

    @Column(name = "image_path")
    private String imagePath;

    @Column(name = "level_number")
    private int levelNumber;

    private String description;
}