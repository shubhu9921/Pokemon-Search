package com.example.demo.Service;

import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.demo.Model.Pokemon;
import com.example.demo.Exception.PokemonNotFoundException;

@Service
public class PokemonService {

    private static final String POKE_API =
            "https://pokeapi.co/api/v2/pokemon/";

    private final RestTemplate restTemplate = new RestTemplate();

    @Cacheable(value = "pokemon", key = "#name.toLowerCase()")
    public Pokemon getPokemonByName(String name) {

        try {
            Map<String, Object> response = restTemplate.getForObject(
                    POKE_API + name.toLowerCase(),
                    Map.class
            );

            Pokemon pokemon = new Pokemon();
            pokemon.setName((String) response.get("name"));
            pokemon.setId((Integer) response.get("id"));
            pokemon.setHeight((Integer) response.get("height"));
            pokemon.setWeight((Integer) response.get("weight"));

            pokemon.setAbilities(
                ((java.util.List<Map<String, Object>>) response.get("abilities"))
                    .stream()
                    .map(a -> (String) ((Map<String, Object>) a.get("ability")).get("name"))
                    .collect(Collectors.toList())
            );

            pokemon.setTypes(
                ((java.util.List<Map<String, Object>>) response.get("types"))
                    .stream()
                    .map(t -> (String) ((Map<String, Object>) t.get("type")).get("name"))
                    .collect(Collectors.toList())
            );

            Map<String, Object> sprites =
                    (Map<String, Object>) response.get("sprites");

            pokemon.setSprite((String) sprites.get("front_default"));

            return pokemon;

        } catch (Exception e) {
            throw new PokemonNotFoundException("Pokemon not found: " + name);
        }
    }
}
