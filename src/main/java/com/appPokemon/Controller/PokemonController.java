package com.appPokemon.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.appPokemon.Entities.Pokemon;
import com.appPokemon.Service.PokemonService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/pokemon")
public class PokemonController {
	
	private final PokemonService pokemonService;
	
	public PokemonController(PokemonService pokemonService) {
		this.pokemonService = pokemonService;
	}

	@GetMapping("/{id}")
	public ResponseEntity<Pokemon> buscaPokemonControlId(@PathVariable Long id) {
		Pokemon pokemon = pokemonService.buscaPokemonId(id);
		if (pokemon != null) {
			return ResponseEntity.ok(pokemon);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@GetMapping
	public ResponseEntity<List<Pokemon>> buscaTodasPokemonsControl() {
		List<Pokemon> pokemons = pokemonService.buscaTodosPokemon();
		return ResponseEntity.ok(pokemons);
	}
	
	@PostMapping
	public ResponseEntity<Pokemon> salvaPokemonsControl(@RequestBody @Valid Pokemon pokemon) {
		Pokemon salvaPokemon = pokemonService.salvaPokemon(pokemon);
		return ResponseEntity.status(HttpStatus.CREATED).body(salvaPokemon);
	}

	
	@PutMapping("/{id}")
	public ResponseEntity<Pokemon> alteraPokemonControl(@PathVariable Long id, @RequestBody @Valid Pokemon pokemon) {
		Pokemon alteraPokemon = pokemonService.alterarPokemon(id, pokemon);
		if (alteraPokemon != null) {
			return ResponseEntity.ok(alteraPokemon);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> apagaPokemonControl(@PathVariable Long id) {
		boolean apagar = pokemonService.apagarPokemon(id);
		
		if (apagar) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		} else {
			return ResponseEntity.notFound().build();
		}
	}
}