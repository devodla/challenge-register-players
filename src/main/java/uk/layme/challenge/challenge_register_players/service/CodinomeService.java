package uk.layme.challenge.challenge_register_players.service;

import java.util.List;

import org.springframework.stereotype.Service;

import uk.layme.challenge.challenge_register_players.model.GrupoCodinome;

@Service
public class CodinomeService {
    
    private final CodinomeRepositoryFactory codinomesRepositoryFactory;

    public CodinomeService(CodinomeRepositoryFactory codinomesRepositoryFactory) {
        this.codinomesRepositoryFactory = codinomesRepositoryFactory;
    }

    public String gerarCodinome(
        GrupoCodinome grupoCodinome,
        List<String> codinomesEmUso) throws Exception {
        var codinomesDisponiveis = listarCodinomesDisponiveis(grupoCodinome, codinomesEmUso);

        if (codinomesDisponiveis.isEmpty())
            throw new Exception("Não há codinomes disponiveis para o grupo " + grupoCodinome.getNome());

        var codinomeSorteado = sortearCodinome(codinomesDisponiveis);
        return codinomeSorteado;
    }

    private String sortearCodinome(List<String> codinomesDisponiveis) {
        return codinomesDisponiveis
            .get((int) (Math.random() * codinomesDisponiveis.size()));
    }

    private List<String> listarCodinomesDisponiveis(
        GrupoCodinome grupoCodinome,
        List<String> codinomesEmUso) throws Exception {
        var codinomes = buscarCodinomes(grupoCodinome);

        var codinomesDisponiveis = codinomes
            .stream()
            .filter(codinome -> !codinomesEmUso.contains(codinome))
            .toList();

        return codinomesDisponiveis;
    }

    private List<String> buscarCodinomes(GrupoCodinome grupoCodinome) throws Exception {
        var repository = codinomesRepositoryFactory.create(grupoCodinome);
        return repository.buscarCodinomes();
    }
}
