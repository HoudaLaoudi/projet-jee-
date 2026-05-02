package org.example.service;

import org.example.level.LevelRule;
import org.example.level.ValidationResult;
import org.example.model.Item;
import org.example.model.Player;
import org.example.model.GameSession;
import org.example.repository.GameSessionRepository;
import org.example.repository.PlayerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class GameService {

    private final Map<Integer, LevelRule> levels;

    @Autowired
    private GameSessionRepository gameSessionRepository;

    @Autowired
    private PlayerRepository playerRepository;

    @Autowired
    public GameService(List<LevelRule> levelRules) {
        this.levels = levelRules.stream()
                .collect(Collectors.toMap(LevelRule::getLevelNumber, r -> r));
    }

    public LevelRule getLevel(int num) {
        return levels.get(num);
    }

    public ValidationResult submitSelection(int levelNum, List<Item> selectedItems) {
        LevelRule rule = getLevel(levelNum);
        int totalWeight = selectedItems.stream().mapToInt(Item::getWeight).sum();
        if (totalWeight > rule.getMaxWeight())
            return ValidationResult.fail("❌ Sac trop lourd ! Maximum : "
                    + rule.getMaxWeight() + " kg, ton sac : " + totalWeight + " kg");
        return rule.validate(selectedItems);
    }

    public int calculateScore(int levelNum, List<Item> items) {
        return getLevel(levelNum).computeScore(items);
    }

    // Sauvegarde ou met à jour la session et retourne true si nouveau meilleur score
    public boolean saveGame(Player player, int levelNum, int score, List<Long> itemIds) {
        GameSession session = gameSessionRepository
                .findTopByPlayerOrderBySavedAtDesc(player);

        if (session == null) {
            session = new GameSession();
            session.setPlayer(player);
        }

        switch (levelNum) {
            case 1 -> session.setScoreLevel1(score);
            case 2 -> session.setScoreLevel2(score);
            case 3 -> session.setScoreLevel3(score);
        }

        session.setLevelNumber(levelNum);
        session.setSavedAt(LocalDateTime.now());
        session.setSelectedItemIds(itemIds);
        gameSessionRepository.save(session);

        // Vérifie si nouveau meilleur score
        boolean newBest = false;
        switch (levelNum) {
            case 1 -> {
                if (score > player.getBestScoreLevel1()) {
                    player.setBestScoreLevel1(score);
                    newBest = true;
                }
            }
            case 2 -> {
                if (score > player.getBestScoreLevel2()) {
                    player.setBestScoreLevel2(score);
                    newBest = true;
                }
            }
            case 3 -> {
                if (score > player.getBestScoreLevel3()) {
                    player.setBestScoreLevel3(score);
                    newBest = true;
                }
            }
        }

        player.setTotalScore(session.getTotalScore());
        playerRepository.save(player);

        return newBest;
    }

    public GameSession getLastSave(Player player) {
        return gameSessionRepository.findTopByPlayerOrderBySavedAtDesc(player);
    }
}