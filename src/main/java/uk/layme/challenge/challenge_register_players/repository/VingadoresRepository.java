package uk.layme.challenge.challenge_register_players.repository;

import java.util.List;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Repository;
import org.springframework.web.client.RestClient;

import com.fasterxml.jackson.databind.ObjectMapper;

import uk.layme.challenge.challenge_register_players.model.GrupoCodinome;
import uk.layme.challenge.challenge_register_players.web.VingadoresDTO;

@Repository
public class VingadoresRepository implements CodinomeRepository {

    @Override
    public List<String> buscarCodinomes() throws Exception {
        var codinomes = RestClient
            .builder()
            .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
            .defaultHeader(HttpHeaders.ACCEPT, MediaType.TEXT_PLAIN_VALUE)
            .baseUrl(GrupoCodinome.VINGADORES.getUri())
            .build()
            .get()
            .retrieve()
            .body(String.class);

        var objectMapper = new ObjectMapper();

        var vingadores = objectMapper.readValue(codinomes, VingadoresDTO.class);
 
        return vingadores.getCodinomes();
    }
}
