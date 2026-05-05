package com.appPokemon.Entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Pokemon {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotNull
	@NotBlank
	private String especie;
	
	@NotNull
	@NotBlank
	private String tipo;
	
	@Min(1)
	@Max(50)
	@NotNull
	private int nivel;
	
	@Min(1)
	@Max(255)
	@NotNull
	private int hp;
	
	@NotNull
	private int peso;
	
	@NotNull
	private int ataque;
	
	@NotNull
	private int defesa;
	
	@Min(5)
	@Max(255)
	@NotNull
	private int velocidade;
	
	@NotNull
	@NotBlank
	private String habilidades;
	
	@NotNull
	@NotBlank
	private String status;
	
	@NotNull
	@NotBlank
	private String experiencia;
	
	@NotNull
	@NotBlank
	private String evolucao;
	
	@NotNull
	@NotBlank
	private String fraqueza;
	
}
