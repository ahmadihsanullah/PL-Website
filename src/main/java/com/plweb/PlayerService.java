package com.plweb;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;

@Service
public class PlayerService {
    private final PlayerRepository playerRepository;

    @Autowired
    public PlayerService(PlayerRepository playerRepository) {
        this.playerRepository = playerRepository;
    }

    public Player addPlayer(Player player) {
        return playerRepository.save(player);
    }

    public Player updatePlayer(Player updatedPlayer) {
        Optional<Player> existingPlayer = playerRepository.findByName(updatedPlayer.getName());

        if (existingPlayer.isPresent()) {
            Player playerToUpdate = existingPlayer.get();
            playerToUpdate.setName(updatedPlayer.getName());
            playerToUpdate.setTeam(updatedPlayer.getTeam());
            playerToUpdate.setPos(updatedPlayer.getPos());
            playerToUpdate.setNation(updatedPlayer.getNation());
            playerRepository.save(playerToUpdate);
            return playerToUpdate;
        }
        return null;
    }

    @Transactional
    public void deletePlayer(String playerName) {
        playerRepository.deleteByName(playerName);
    }

    public List<Player> searchPlayers(String team, String name, String pos, String nation) {
        if (team != null && pos != null) {
            return playerRepository.findByTeamAndPos(team, pos);
        }
        if (team != null) {
            return playerRepository.findAllByTeam(team);
        }
        if (name != null) {
            return playerRepository.findByNameContaining(name);
        }
        if (pos != null) {
            return playerRepository.findAllByPos(pos);
        }
        if (nation != null) {
            return playerRepository.findByNation(nation);
        }

        return playerRepository.findAll();
    }
}
