package org.example.level;

import org.example.model.Item;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class CamperLevel implements LevelRule {

    @Override
    public int getLevelNumber() { return 1; }

    @Override
    public String getLevelName() { return "Le Campeur"; }

    @Override
    public String getDescription() {
        return "Tu pars camper en forêt. Tu dois obligatoirement emporter de la nourriture !";
    }

    @Override
    public int getMaxWeight() { return 10; }

    @Override
    public List<Item> getAvailableItems() { return List.of(); }

    @Override
    public ValidationResult validate(List<Item> selected) {
        if (selected.isEmpty())
            return ValidationResult.fail("Ton sac est vide !");

        boolean hasFood = selected.stream()
                .anyMatch(i -> "food".equals(i.getCategory()));
        if (!hasFood)
            return ValidationResult.fail(" Tu dois emporter au moins un aliment !");

        return ValidationResult.ok();
    }

    @Override
    public int computeScore(List<Item> selected) {
        return selected.stream().mapToInt(Item::getValue).sum();
    }
    @Override
    public int getMaxScore() { return 97; }
}