package fazendo.pokedex.poke.controller;

import fazendo.pokedex.poke.dto.PokemonDTO;
import fazendo.pokedex.poke.service.PokemonService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/poke")
public class PokemonController {

    private final PokemonService service;

    public PokemonController(PokemonService service) {
        this.service = service;
    }

    // GET localhost:8080/poke/pikachu
    @GetMapping("/{nome}")
    public PokemonDTO buscar(@PathVariable String nome) {

        PokemonDTO dto = service.buscarPokemon(nome);

        service.processarEGuardar(dto);

        return dto;
    }

    // POST localhost:8080/poke (Para salvar manualmente)
    @PostMapping
    public void salvar(@RequestBody PokemonDTO dto) {
        service.processarEGuardar(dto);
    }
}