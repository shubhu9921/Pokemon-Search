package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class PokemonSearchApplication {

	public static void main(String[] args) {
		SpringApplication.run(PokemonSearchApplication.class, args);
		System.out.println("pokemon is reday to go");
	}

}
