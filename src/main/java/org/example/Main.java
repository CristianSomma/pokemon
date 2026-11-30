package org.example;

import org.example.controllers.PokemonService;
import org.example.controllers.PokemonService;
import org.example.models.Pokemon;

public class Main {

    public static void main(String[] args) {

        try {
            PokemonService service = new PokemonService();

            IO.print("Enter Pokemon name: ");
            String pokemonName = IO.readln();

            Pokemon pokemon = service.getPokemonByName(pokemonName);

            IO.println(pokemon);

        } catch (Exception e) {
            IO.println("Error: " + e.getMessage());
        }
    }
}