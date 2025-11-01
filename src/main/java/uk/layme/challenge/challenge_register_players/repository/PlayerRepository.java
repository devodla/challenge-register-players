package uk.layme.challenge.challenge_register_players.repository;

import java.util.List;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import uk.layme.challenge.challenge_register_players.model.GrupoCodinome;
import uk.layme.challenge.challenge_register_players.model.Player;

@Repository
public class PlayerRepository {
    private final JdbcClient jdbcClient;

    public PlayerRepository(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    public Player salvar(Player player) {
        jdbcClient.sql("""
            INSERT INTO JOGADORES (nome, email, telefone, codinome, grupo_codinome)
            VALUES (:nome, :email, :telefone, :codinome, :grupoCodinome)
        """)
        .param("nome", player.nome())
        .param("email", player.email())
        .param("telefone", player.telefone())
        .param("codinome", player.codinome())
        .param("grupoCodinome", player.grupoCodinome().name())
        .update();

        return player;
    }

    public List<String> listarCodinomesPorGrupo(GrupoCodinome grupoCodinome) {
        return jdbcClient.sql("SELECT distinct(codinome) FROM JOGADORES WHERE grupo_codinome = :grupoCodinome")
            .param("grupoCodinome", grupoCodinome.name())
            .query(String.class)
            .list();
    }
}
