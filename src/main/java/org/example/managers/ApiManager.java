package org.example.managers;

import com.google.gson.Gson;
import org.example.models.Pokemon;
import org.example.models.PokemonResponse;
import org.example.models.Type;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;

public class ApiManager {
    private static ApiManager instance = null;
    private static final Gson json = new Gson();
    private static final String BASE_URL = "https://pokeapi.co/api/v2";
    private final HttpClient client;

    private ApiManager() {
        this.client = HttpClient.newHttpClient();
    }

    public static ApiManager getInstance() {
        if(instance == null)
            instance = new ApiManager();

        return instance;
    }

    public Pokemon getPokemonBy(String name) {
        // controlli parametro...

        URI fullUrl = URI.create(
                String.format("%s/pokemon/%s", BASE_URL, name)
        );

        try {

            HttpResponse<String> response = sendRequest(fullUrl);
            PokemonResponse record = json.fromJson(response.body(), PokemonResponse.class);

            return buildPokemon(record);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    private HttpResponse<String> sendRequest(URI url) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .GET()
                .uri(url)
                .build();

        HttpResponse<String> response = this.client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );

        int responseStatus = response.statusCode();
        if(responseStatus != 200)
            throw new IOException("RESPONSE ERROR: " + responseStatus);

        return response;
    }

    private Pokemon buildPokemon(PokemonResponse record) {
        // controlli parametro...

        List<String> types = new ArrayList<>();
        for (Type type : record.types()) {
            String typeName = type.type().name();
            types.add(typeName);
        }

        return new Pokemon(record.id(), record.name(), types);
    }
}
