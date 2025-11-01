package uk.layme.challenge.challenge_register_players.repository;

import java.util.List;

import org.springframework.stereotype.Repository;
import org.springframework.web.client.RestClient;

import com.fasterxml.jackson.dataformat.xml.XmlMapper;

import uk.layme.challenge.challenge_register_players.model.GrupoCodinome;
import uk.layme.challenge.challenge_register_players.web.LigaDaJusticaDTO;

@Repository
public class LigaDaJusticaRepository implements CodinomeRepository {

    @Override
    public List<String> buscarCodinomes() throws Exception {
        var codinomes = RestClient.builder()
            .baseUrl(GrupoCodinome.LIGA_DA_JUSTICA.getUri())
            .build()
            .get()
            .retrieve()
            .body(String.class);
            
        var xmlMapper = new XmlMapper();
        var ligaDaJustica = xmlMapper.readValue(codinomes, LigaDaJusticaDTO.class);
        return ligaDaJustica.getCodinomes();
    }
}
