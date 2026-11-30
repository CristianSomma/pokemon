package org.example.controllers;

import org.example.managers.ApiManager;
import org.example.managers.DatabaseManager;
import org.example.models.Pokemon;

import java.sql.SQLException;
import java.util.Locale;
import java.util.Objects;

public class PokemonService {
    private final ApiManager apiManager;
    private final DatabaseManager databaseManager;

    public PokemonService() throws SQLException {
        apiManager = ApiManager.getInstance();
        databaseManager = DatabaseManager.getInstance();
    }

    public Pokemon getPokemonByName(String name) {
        Objects.requireNonNull(name, "Pokemon's name cannot be null");

        if (name.isBlank())
            throw new IllegalArgumentException("Pokemon's name cannot be blank.");

        String normalizedName = name.trim().toLowerCase(Locale.ROOT);
        Pokemon databaseRetrievedPokemon = databaseManager.getPokemonByName(normalizedName);

        if (databaseRetrievedPokemon != null)
            return databaseRetrievedPokemon;

        Pokemon apiRetrievedPokemon = apiManager.getPokemonBy(normalizedName);
        databaseManager.addPokemon(apiRetrievedPokemon);
        return apiRetrievedPokemon;
    }
}
