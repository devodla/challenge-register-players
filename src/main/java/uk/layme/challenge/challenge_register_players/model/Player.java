package uk.layme.challenge.challenge_register_players.model;

public record Player(
    String nome,
    String email,
    String telefone,
    String codinome,
    GrupoCodinome grupoCodinome
) {
    
}
