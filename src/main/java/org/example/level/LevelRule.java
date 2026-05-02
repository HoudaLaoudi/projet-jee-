package org.example.level;

import org.example.model.Item;
import java.util.List;

public interface LevelRule {

    int getLevelNumber();
    String getLevelName();
    String getDescription();
    int getMaxWeight();
    List<Item> getAvailableItems();

    ValidationResult validate(List<Item> selectedItems);
    int computeScore(List<Item> selectedItems);
    int getMaxScore();
}