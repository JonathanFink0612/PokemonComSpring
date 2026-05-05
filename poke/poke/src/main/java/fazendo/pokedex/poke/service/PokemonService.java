package fazendo.pokedex.poke.service;

import fazendo.pokedex.poke.entity.PokemonEntity;
import fazendo.pokedex.poke.dto.PokemonDTO;
import fazendo.pokedex.poke.repository.PokemonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class PokemonService implements BuscarPokemonInterface {

    @Autowired
    private PokemonRepository repository;

    public void processarEGuardar(PokemonDTO dto) {
        PokemonEntity novaEntidade = new PokemonEntity(dto);
        repository.save(novaEntidade);
    }

    public PokemonDTO buscarPokemon(String nome) {

        RestTemplate restTemplate = new RestTemplate();
        String url = "https://pokeapi.co/api/v2/pokemon/" + nome.toLowerCase();

        try {
            return restTemplate.getForObject(url, PokemonDTO.class);

        } catch (Exception e) {
            System.out.println("Erro ao buscar o Pokémon: " + e.getMessage());
            return null;
        }



    }
}