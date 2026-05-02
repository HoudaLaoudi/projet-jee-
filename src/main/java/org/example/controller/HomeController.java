package org.example.controller;

import java.util.Optional;
import org.example.model.Player;
import org.example.repository.PlayerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;

@Controller
public class HomeController {

    @Autowired
    private PlayerRepository playerRepository;

    @GetMapping("/")
    public String home() {
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam("username") String username,
                        @RequestParam("password") String password,
                        HttpSession session,
                        Model model) {
        Optional<Player> found = playerRepository.findByNameAndPassword(username, password);
        if (found.isEmpty()) {
            model.addAttribute("error", "❌ Nom d'utilisateur ou mot de passe incorrect !");
            return "login";
        }
        Player player = playerRepository.findById(found.get().getId()).orElse(found.get());
        session.setAttribute("player", player);
        return "redirect:/home";
    }

    @GetMapping("/home")
    public String gamePage(HttpSession session, Model model) {
        Player player = (Player) session.getAttribute("player");
        if (player == null) return "redirect:/login";

        // Toujours recharger depuis la BDD
        player = playerRepository.findById(player.getId()).orElse(player);
        session.setAttribute("player", player);

        model.addAttribute("player", player);
        return "home";
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/register")
    public String register(@RequestParam("username") String username,
                           @RequestParam("password") String password,
                           @RequestParam("confirmPassword") String confirmPassword,
                           HttpSession session,
                           Model model) {

        if (!password.equals(confirmPassword)) {
            model.addAttribute("error", "❌ Les mots de passe ne correspondent pas !");
            return "register";
        }

        if (playerRepository.findByName(username).isPresent()) {
            model.addAttribute("error", "❌ Ce nom d'utilisateur existe déjà !");
            return "register";
        }

        Player player = new Player();
        player.setName(username);
        player.setPassword(password);
        player.setTotalScore(0);
        player.setCurrentLevel(1);
        playerRepository.save(player);

        session.setAttribute("player", player);
        return "redirect:/home";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}