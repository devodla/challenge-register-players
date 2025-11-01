package uk.layme.challenge.challenge_register_players.service;

import java.util.List;

import org.springframework.stereotype.Service;

import uk.layme.challenge.challenge_register_players.model.GrupoCodinome;
import uk.layme.challenge.challenge_register_players.model.Player;
import uk.layme.challenge.challenge_register_players.repository.PlayerRepository;

@Service
public class PlayerService {

    private final CodinomeService codinomeService;
    private final PlayerRepository playerRepository;

    public PlayerService(CodinomeService codinomeService, PlayerRepository playerRepository) {
        this.codinomeService = codinomeService;
        this.playerRepository = playerRepository;
    }
    
    public Player registrarPlayer(Player player) throws Exception {
        var codinomesEmUso = listarCodinomesEmUso(player.grupoCodinome());
        var novoCodinome = codinomeService.gerarCodinome(player.grupoCodinome(), codinomesEmUso);

        var novoPlayer = new Player(
            player.nome(),
            player.email(),
            player.telefone(),
            novoCodinome,
            player.grupoCodinome()
        );
        
        return playerRepository.salvar(novoPlayer);
    }

    private List<String> listarCodinomesEmUso(GrupoCodinome grupoCodinome) {
        return playerRepository.listarCodinomesPorGrupo(grupoCodinome);
    }
}
