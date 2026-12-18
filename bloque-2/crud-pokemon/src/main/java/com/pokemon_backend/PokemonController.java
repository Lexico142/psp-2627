package com.pokemon_backend;

import com.pokemon_backend.infraestructura.Repositorio;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pokemons")
public class PokemonController {

    private final Repositorio repositorio;

    public PokemonController(Repositorio repositorio) {
        this.repositorio = repositorio;
    }

    @PostMapping
    public Pokemon createPokemon(@RequestBody Pokemon pokemon) {
        repositorio.createPokemon(pokemon);
        List<Pokemon> lista = repositorio.getPokemons();
        return lista.get(lista.size() - 1);
    }

    @PatchMapping("/{id}")
    public Pokemon updatePokemon(@PathVariable int id, @RequestBody Pokemon pokemon) {
        pokemon.setId(id);
        repositorio.updatePokemon(pokemon);
        return repositorio.getPokemonById(pokemon.getId());
    }

    @GetMapping("/{id}")
    public Pokemon getPokemonById(@PathVariable int id) {
        return repositorio.getPokemonById(id);
    }

    @GetMapping
    public List<Pokemon> getPokemons() {
        return repositorio.getPokemons();
    }

    @DeleteMapping("/{id}")
    public String deletePokemon(@PathVariable int id) {
        repositorio.deletePokemon(id);
        return "Pokemon borrado";
    }
}
