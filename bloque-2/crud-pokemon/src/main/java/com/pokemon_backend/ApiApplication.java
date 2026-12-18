package com.pokemon_backend;

import com.pokemon_backend.infraestructura.Repositorio;
import com.pokemon_backend.infraestructura.SqliteDataSourceConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;
import java.util.List;

@SpringBootApplication
public class ApiApplication {

	public static void main(String[] args) throws Exception {

		SqliteDataSourceConfig config = new SqliteDataSourceConfig();
		DataSource dataSource = config.dataSource();

		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		Repositorio repositorio = new Repositorio(jdbcTemplate);
		repositorio.init();

		repositorio.createPokemon(new Pokemon("Pikachu", "Electric", 112, 35, 60));
		repositorio.createPokemon(new Pokemon("Charmander", "Fire", 62, 5, 85));

		List<Pokemon> todos = repositorio.getPokemons();
		System.out.println("Todos: " + todos);

		int idPikachu = todos.get(todos.size() - 2).getId();
		int idCharmander = todos.get(todos.size() - 1).getId();

		System.out.println("ID Pikachu: " + repositorio.getPokemonById(idPikachu));

		repositorio.updatePokemon(new Pokemon(idPikachu, "Pikachu", "Electric", 150, 35, 60));
		System.out.println("Actualizado: " + repositorio.getPokemonById(idPikachu));

		repositorio.deletePokemon(idCharmander);
		System.out.println("Tras borrar Charmander: " + repositorio.getPokemons());

		SpringApplication.run(ApiApplication.class, args);
	}
}