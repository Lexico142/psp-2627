package com.pokemon_backend;

import com.pokemon_backend.infraestructura.Repositorio;
import com.pokemon_backend.infraestructura.SqliteDataSourceConfig;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;

public class ApiApplication {

	public static void main(String[] args) throws Exception {
		SqliteDataSourceConfig config = new SqliteDataSourceConfig();
		DataSource dataSource = config.dataSource();

		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		Repositorio repositorio = new Repositorio(jdbcTemplate);

		repositorio.init();

		repositorio.deletePokemon(1);
		repositorio.deletePokemon(2);

		repositorio.createPokemon(new Pokemon(1, "Pikachu", "Electric", 112, 35, 60));
		repositorio.createPokemon(new Pokemon(2, "Charmander", "Fire", 62, 5, 85));

		System.out.println("Todos: " + repositorio.getPokemons());
		System.out.println("ID 1: " + repositorio.getPokemonById(1));

		repositorio.updatePokemon(new Pokemon(1, "Pikachu", "Electric", 150, 35, 60));
		System.out.println("Actualizado: " + repositorio.getPokemonById(1));

		repositorio.deletePokemon(2);
		System.out.println("Tras borrar ID 2: " + repositorio.getPokemons());
	}
}