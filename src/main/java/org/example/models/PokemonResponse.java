package org.example.models;

import org.example.models.Type;
import java.util.List;

public record PokemonResponse(int id, String name, List<Type> types) {
}
