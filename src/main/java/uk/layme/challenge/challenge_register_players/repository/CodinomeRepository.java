package uk.layme.challenge.challenge_register_players.repository;

import java.util.List;

public interface CodinomeRepository {
    List<String> buscarCodinomes() throws Exception;
}
