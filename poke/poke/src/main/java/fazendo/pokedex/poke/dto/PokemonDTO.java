package fazendo.pokedex.poke.dto;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)//ISSO IGNORA OS OUTROS 500 CAMPOS Q NAO QUERO E PEGA SOMENTE O NECESSARIO
public record PokemonDTO(String name, int weight, int height) {}