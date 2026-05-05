package fazendo.pokedex.poke.entity;

import fazendo.pokedex.poke.dto.PokemonDTO;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "pokemon")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class PokemonEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private int weight;
    private int height;

    // Construtor manual para facilitar a conversão do DTO
    public PokemonEntity(PokemonDTO dto) {
        this.name = dto.name();
        this.weight = dto.weight();
        this.height = dto.height();
    }
}