package com.pokemon.mongo.app;

import com.pokemon.mongo.config.MongoConnection;
import com.pokemon.mongo.dao.AdestradorDAO;
import com.pokemon.mongo.dao.PokemonDAO;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        PokemonDAO pokemonDAO = new PokemonDAO();
        AdestradorDAO adestradorDAO = new AdestradorDAO();
        pokemonDAO.crearColeccion();
        adestradorDAO.crearColeccion();
        pokemonDAO.inserirPokemon("Charizard", Arrays.asList("Lume", "Voador"), 36, Arrays.asList("Mar Chamas", "Poder Solar"));
        pokemonDAO.inserirPokemon("Pikachu", Arrays.asList("Eléctrico"), 25, Arrays.asList("Electricidade Estática", "Pararraios"));
        pokemonDAO.inserirPokemon("Gengar", Arrays.asList("Fantasma", "Veleno"), 40, Arrays.asList("Corpo Maldito"));

        adestradorDAO.inserirAdestrador("Ash Ketchum", 10, "Pueblo Paleta");
        adestradorDAO.inserirAdestrador("Misty", 12, "Ciudad Celeste");

        pokemonDAO.lerPokemons();
        adestradorDAO.lerAdestradores();

        System.out.println("\n--- MODIFICANDO DATOS ---");
        pokemonDAO.modificarNivel("Pikachu", 50);
        adestradorDAO.modificarCidade("Ash Ketchum", "Ciudad Luminalia");

        System.out.println("\n--- BORRANDO DATOS ---");
        pokemonDAO.borrarPokemon("Gengar");
        adestradorDAO.borrarAdestrador("Misty");

        pokemonDAO.lerPokemons();
        adestradorDAO.lerAdestradores();

        MongoConnection.close();
    }
}