package org.example.managers;

import org.example.models.Pokemon;

import javax.xml.crypto.Data;
import java.sql.*;
import java.util.List;

public class DatabaseManager implements AutoCloseable {
    private static final String URL = "jdbc:sqlite:identifier.sqlite";
    private static DatabaseManager instance;
    private final Connection connection;

    private DatabaseManager() throws SQLException {
        this.connection = DriverManager.getConnection(URL);
        buildTables();
    }

    public static DatabaseManager getInstance() throws SQLException {
        if (instance == null)
            instance = new DatabaseManager();

        return instance;
    }

    private void buildTables() {
        String query = "CREATE TABLE IF NOT EXISTS pokemons (" +
                "id INTEGER NOT NULL PRIMARY KEY," +
                "name TEXT NOT NULL UNIQUE," +
                "types TEXT" +
                ");";

        try (Statement statement = connection.createStatement()) {
            statement.executeUpdate(query);
        } catch (SQLException e) {
            throw new RuntimeException("Unable to create database tables.", e);
        }
    }

    public Pokemon getPokemonByName(String name) {
        String query = "SELECT * " +
                "FROM pokemons " +
                "WHERE name = ?";

        try (PreparedStatement statement = this.connection.prepareStatement(query)) {
            statement.setString(1, name);

            try (ResultSet result = statement.executeQuery()) {
                if (!result.next())
                    return null;

                int retrievedId = result.getInt("id");
                String retrievedName = result.getString("name");
                String types = result.getString("types");

                List<String> retrievedTypes = types == null || types.isBlank()
                        ? List.of()
                        : List.of(types.split(";"));

                return new Pokemon(
                        retrievedId,
                        retrievedName,
                        retrievedTypes
                );
            }
        } catch (SQLException e) {
            throw new RuntimeException("Unable to retrieve Pokémon.", e);        }
    }

    public boolean addPokemon(Pokemon pokemon) {
        if(getPokemonByName(pokemon.getName()) != null)
            return false;
        
        String query = "INSERT INTO pokemons (id, name, types)" +
                " VALUES (?, ?, ?);";
        
        try (PreparedStatement statement = this.connection.prepareStatement(query)) {
            statement.setInt(1, pokemon.getId());
            statement.setString(2, pokemon.getName());
            statement.setString(3, buildTypes(pokemon.getTypes()));
            int affectedRows = statement.executeUpdate();

            return affectedRows > 0;

        } catch (SQLException e) {
            if (e.getErrorCode() == 19) {
                return false;
            }

            throw new RuntimeException("Unable to insert Pokémon.", e);
        }
    }

    @Override
    public void close() throws SQLException {
        connection.close();
    }

    private String buildTypes(List<String> types) {
        return String.join(";", types);
    }
}
