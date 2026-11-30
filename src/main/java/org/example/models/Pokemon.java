package org.example.models;

import java.util.List;

public class Pokemon {
    private final int id;
    private final String name;
    private final List<String> types;

    public Pokemon(int id, String name, List<String> types) {
        this.id = id;
        this.name = name;
        this.types = List.copyOf(types);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<String> getTypes() {
        return types;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("POKEMON:\n")
                .append("Name -> ").append(this.name)
                .append("\n")
                .append(formatTypes());

        return sb.toString();
    }

    private String formatTypes() {
        StringBuilder types = new StringBuilder();
        int typesCounter = 0;

        for(String type : this.types) {
            types.append(
                    String.format(
                            "Type %d -> %s\n",
                            ++typesCounter,
                            type
                    )
            );
        }

        return types.toString();
    }
}
