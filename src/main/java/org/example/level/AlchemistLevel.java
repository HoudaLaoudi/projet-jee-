package org.example.level;

import org.example.model.Item;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class AlchemistLevel implements LevelRule {

    @Override
    public int getLevelNumber() { return 3; }

    @Override
    public String getLevelName() { return "L'Alchimiste"; }

    @Override
    public String getDescription() {
        return "Tu es alchimiste ! Tu dois emporter des potions mais attention, " +
                "tu ne peux pas mélanger Eau et Feu dans ton sac !";
    }

    @Override
    public int getMaxWeight() { return 15; }

    @Override
    public List<Item> getAvailableItems() { return List.of(); }

    @Override
    public ValidationResult validate(List<Item> selected) {
        if (selected.isEmpty())
            return ValidationResult.fail("❌ Ton sac est vide !");

        boolean hasPotion = selected.stream()
                .anyMatch(i -> "potion".equals(i.getCategory()));
        if (!hasPotion)
            return ValidationResult.fail(" L'alchimiste doit emporter au moins une potion !");

        boolean hasWater = selected.stream()
                .anyMatch(i -> "water".equals(i.getCategory()));
        boolean hasFire = selected.stream()
                .anyMatch(i -> "fire".equals(i.getCategory()));
        if (hasWater && hasFire)
            return ValidationResult.fail(" Incompatible : tu ne peux pas mélanger Eau et Feu !");

        return ValidationResult.ok();
    }

    @Override
    public int computeScore(List<Item> selected) {
        return selected.stream()
                .mapToInt(Item::getValue)
                .sum();
    }
    @Override
    public int getMaxScore() { return 212; }
}