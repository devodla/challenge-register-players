package uk.layme.challenge.challenge_register_players.web;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import uk.layme.challenge.challenge_register_players.model.Player;
import uk.layme.challenge.challenge_register_players.service.PlayerService;

@RestController
@RequestMapping("cadastro-player")
public class CadastroPlayerController {
    private final PlayerService playerService;
    
    public CadastroPlayerController(PlayerService playerService) {
        this.playerService = playerService;
    }

    @PostMapping
    public Player cadastrarJogador(@RequestBody Player player) {
        try {
            return playerService.registrarPlayer(player);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao registrar jogador", e);
        }
    }
}
