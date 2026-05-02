package org.example.repository;

import org.example.model.Player;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;
import java.util.Optional;

@Repository
@Transactional
public class PlayerRepository {

    @PersistenceContext
    private EntityManager em;

    public void save(Player player) {
        if (player.getId() == null)
            em.persist(player);
        else
            em.merge(player);
    }

    public Optional<Player> findById(Long id) {
        return Optional.ofNullable(em.find(Player.class, id));
    }

    public Optional<Player> findByName(String name) {
        return em.createQuery(
                        "SELECT p FROM Player p WHERE p.name = :name", Player.class)
                .setParameter("name", name)
                .getResultStream().findFirst();
    }

    public Optional<Player> findByNameAndPassword(String name, String password) {
        return em.createQuery(
                        "SELECT p FROM Player p WHERE p.name = :name AND p.password = :password", Player.class)
                .setParameter("name", name)
                .setParameter("password", password)
                .getResultStream().findFirst();
    }

    public List<Player> findAll() {
        return em.createQuery("SELECT p FROM Player p", Player.class).getResultList();
    }
}