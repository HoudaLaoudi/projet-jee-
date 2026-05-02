package org.example.level;

import org.example.model.Item;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class AlpinistLevel implements LevelRule {

    @Override
    public int getLevelNumber() { return 2; }

    @Override
    public String getLevelName() { return "L'Alpiniste"; }

    @Override
    public String getDescription() {
        return "Tu escalades une montagne en conditions extrêmes ! " +
                "Tu dois obligatoirement emporter au moins 2 équipements de froid !";
    }

    @Override
    public int getMaxWeight() { return 12; }

    @Override
    public List<Item> getAvailableItems() { return List.of(); }

    @Override
    public ValidationResult validate(List<Item> selected) {
        if (selected.isEmpty())
            return ValidationResult.fail("❌ Ton sac est vide !");

        long coldCount = selected.stream()
                .filter(i -> "cold_gear".equals(i.getCategory()))
                .count();
        if (coldCount < 2)
            return ValidationResult.fail("❌ Tu dois emporter au moins 2 équipements de froid !");

        boolean hasFood = selected.stream()
                .anyMatch(i -> "food".equals(i.getCategory())
                        || "liquid".equals(i.getCategory()));
        if (!hasFood)
            return ValidationResult.fail("❌ Conditions extrêmes : emporte de la nourriture ou de l'eau !");

        return ValidationResult.ok();
    }

    @Override
    public int computeScore(List<Item> selected) {
        return selected.stream().mapToInt(Item::getValue).sum();
    }

    @Override
    public int getMaxScore() { return 146; }
}