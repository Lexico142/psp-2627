package com.pokemon_backend.infraestructura;

import com.pokemon_backend.Pokemon;
import jakarta.annotation.PostConstruct;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class Repositorio {

    private final JdbcTemplate jdbcTemplate;

    public Repositorio(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @PostConstruct
    public void init() {
        String sql = "CREATE TABLE IF NOT EXISTS pokemons (" +
                "id INTEGER PRIMARY KEY, " +
                "name TEXT, " +
                "type TEXT, " +
                "base_experience INTEGER, " +
                "pokemon_order INTEGER, " +
                "weight INTEGER)";
        jdbcTemplate.execute(sql);
    }

    public void createPokemon(Pokemon pokemon) {
        String sql = "INSERT INTO pokemons (id, name, type, base_experience, pokemon_order, weight) VALUES (?, ?, ?, ?, ?, ?)";
        jdbcTemplate.update(
                sql,
                pokemon.getId(),
                pokemon.getName(),
                pokemon.getType(),
                pokemon.getBaseExperience(),
                pokemon.getOrder(),
                pokemon.getWeight()
        );
    }

    public void updatePokemon(Pokemon pokemon) {
        String sql = "UPDATE pokemons SET name = ?, type = ?, base_experience = ?, pokemon_order = ?, weight = ? WHERE id = ?";
        jdbcTemplate.update(
                sql,
                pokemon.getName(),
                pokemon.getType(),
                pokemon.getBaseExperience(),
                pokemon.getOrder(),
                pokemon.getWeight(),
                pokemon.getId()
        );
    }

    public Pokemon getPokemonById(int id) {
        String sql = "SELECT id, name, type, base_experience, pokemon_order, weight FROM pokemons WHERE id = ?";
        return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> new Pokemon(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("type"),
                rs.getInt("base_experience"),
                rs.getInt("pokemon_order"),
                rs.getInt("weight")
        ), id);
    }

    public List<Pokemon> getPokemons() {
        String sql = "SELECT id, name, type, base_experience, pokemon_order, weight FROM pokemons";
        return jdbcTemplate.query(sql, (rs, rowNum) -> new Pokemon(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("type"),
                rs.getInt("base_experience"),
                rs.getInt("pokemon_order"),
                rs.getInt("weight")
        ));
    }

    public void deletePokemon(int id) {
        String sql = "DELETE FROM pokemons WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }
}
