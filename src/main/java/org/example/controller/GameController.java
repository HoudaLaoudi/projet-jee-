package org.example.controller;

import org.example.level.LevelRule;
import org.example.level.ValidationResult;
import org.example.model.Item;
import org.example.model.Player;
import org.example.model.GameSession;
import org.example.repository.GameSessionRepository;
import org.example.repository.PlayerRepository;
import org.example.service.GameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.List;
import java.util.ArrayList;

@Controller
@RequestMapping("/game")
public class GameController {

    @Autowired
    private GameService gameService;

    @Autowired
    private GameSessionRepository gameSessionRepository;

    @Autowired
    private PlayerRepository playerRepository;

    @PersistenceContext
    private EntityManager em;

    @GetMapping("/level/{num}")
    public String showLevel(@PathVariable("num") int num,
                            Model model,
                            HttpSession session) {
        Player player = (Player) session.getAttribute("player");
        if (player == null) return "redirect:/";

        LevelRule level = gameService.getLevel(num);
        if (level == null) return "redirect:/";

        List<Item> items = em.createQuery(
                        "SELECT i FROM Item i WHERE i.levelNumber = :lvl", Item.class)
                .setParameter("lvl", num)
                .getResultList();

        model.addAttribute("level", level);
        model.addAttribute("items", items);
        model.addAttribute("player", player);
        model.addAttribute("selectedIds", new ArrayList<>());
        return "game/level" + num;
    }

    @PostMapping("/submit")
    public String submit(@RequestParam("levelNum") int levelNum,
                         @RequestParam(name = "itemIds", required = false) List<Long> itemIds,
                         HttpSession session,
                         Model model) throws UnsupportedEncodingException {
        Player player = (Player) session.getAttribute("player");
        if (player == null) return "redirect:/";

        if (itemIds == null) itemIds = new ArrayList<>();

        List<Item> selectedItems = new ArrayList<>();
        for (Long id : itemIds) {
            Item item = em.find(Item.class, id);
            if (item != null) selectedItems.add(item);
        }

        ValidationResult result = gameService.submitSelection(levelNum, selectedItems);

        if (!result.isValid()) {
            String encodedError = URLEncoder.encode(result.getErrorMessage(), "UTF-8");
            return "redirect:/game/gameover?level=" + levelNum + "&error=" + encodedError;
        }

        int score = gameService.calculateScore(levelNum, selectedItems);

        if (levelNum >= player.getCurrentLevel())
            player.setCurrentLevel(levelNum + 1);

        // saveGame retourne true si nouveau meilleur score
        boolean newBest = gameService.saveGame(player, levelNum, score, itemIds);

        player = playerRepository.findById(player.getId()).orElse(player);
        session.setAttribute("player", player);

        return "redirect:/game/result?level=" + levelNum + "&score=" + score + "&newBest=" + newBest;
    }

    @GetMapping("/gameover")
    public String gameover(@RequestParam("level") int level,
                           @RequestParam("error") String error,
                           HttpSession session,
                           Model model) {
        Player player = (Player) session.getAttribute("player");
        if (player == null) return "redirect:/";

        model.addAttribute("level", level);
        model.addAttribute("error", error);
        model.addAttribute("player", player);
        model.addAttribute("levelName", gameService.getLevel(level).getLevelName());
        return "gameover";
    }

    @GetMapping("/result")
    public String result(@RequestParam("level") int level,
                         @RequestParam("score") int score,
                         @RequestParam(name = "newBest", defaultValue = "false") boolean newBest,
                         HttpSession session,
                         Model model) {
        Player player = (Player) session.getAttribute("player");
        if (player == null) return "redirect:/";

        int maxScore = gameService.getLevel(level).getMaxScore();
        model.addAttribute("score", score);
        model.addAttribute("maxScore", maxScore);
        model.addAttribute("newBest", newBest);
        model.addAttribute("level", level);
        model.addAttribute("levelName", gameService.getLevel(level).getLevelName());
        model.addAttribute("player", player);
        model.addAttribute("hasNext", level < 3);
        return "result";
    }

    @GetMapping("/resume")
    public String resume(HttpSession session) {
        Player player = (Player) session.getAttribute("player");
        if (player == null) return "redirect:/";

        GameSession last = gameService.getLastSave(player);
        if (last == null) return "redirect:/game/level/1";

        return "redirect:/game/level/" + last.getLevelNumber();
    }
}