package uk.layme.challenge.challenge_register_players.service;

import org.springframework.stereotype.Component;

import uk.layme.challenge.challenge_register_players.model.GrupoCodinome;
import uk.layme.challenge.challenge_register_players.repository.CodinomeRepository;
import uk.layme.challenge.challenge_register_players.repository.LigaDaJusticaRepository;
import uk.layme.challenge.challenge_register_players.repository.VingadoresRepository;

@Component
public class CodinomeRepositoryFactory {
    private final LigaDaJusticaRepository ligaDaJusticaRepository;
    private final VingadoresRepository vingadoresRepository;

    public CodinomeRepositoryFactory(
        LigaDaJusticaRepository ligaDaJusticaRepository,
        VingadoresRepository vingadoresRepository
    ) {
        this.ligaDaJusticaRepository = ligaDaJusticaRepository;
        this.vingadoresRepository = vingadoresRepository;
    }

    public CodinomeRepository create(GrupoCodinome grupoCodinome) {
        return switch (grupoCodinome) {
            case LIGA_DA_JUSTICA -> ligaDaJusticaRepository;
            case VINGADORES -> vingadoresRepository;
        };
    }
}
