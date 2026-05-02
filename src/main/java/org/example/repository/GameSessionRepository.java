package org.example.repository;

import org.example.model.GameSession;
import org.example.model.Player;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;
import java.util.Optional;

@Repository
@Transactional
public class GameSessionRepository {

    @PersistenceContext
    private EntityManager em;

    public void save(GameSession session) {
        if (session.getId() == null)
            em.persist(session);
        else
            em.merge(session);
    }

    public Optional<GameSession> findById(Long id) {
        return Optional.ofNullable(em.find(GameSession.class, id));
    }

    public GameSession findTopByPlayerOrderBySavedAtDesc(Player player) {
        return em.createQuery(
                        "SELECT g FROM GameSession g WHERE g.player = :player " +
                                "ORDER BY g.savedAt DESC", GameSession.class)
                .setParameter("player", player)
                .setMaxResults(1)
                .getResultStream().findFirst().orElse(null);
    }

    public List<GameSession> findByPlayer(Player player) {
        return em.createQuery(
                        "SELECT g FROM GameSession g WHERE g.player = :player", GameSession.class)
                .setParameter("player", player)
                .getResultList();
    }
}