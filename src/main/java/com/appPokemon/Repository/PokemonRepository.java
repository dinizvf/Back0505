package com.appPokemon.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.appPokemon.Entities.Pokemon;

public interface PokemonRepository extends JpaRepository <Pokemon, Long> {

}
