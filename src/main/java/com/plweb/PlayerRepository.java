package com.plweb;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PlayerRepository extends JpaRepository<Player, String> {

    void deleteByName(String playerName);

    Optional<Player> findByName(String name);
    List<Player> findByNameContaining(String name);

    List<Player> findAllByTeam(String teamName);

    List<Player> findAllByPos(String pos);

    List<Player> findByTeamAndPos(String teamName, String pos);

    List<Player> findByNation(String nation);
}
