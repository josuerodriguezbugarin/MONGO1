package com.pokemon.mongo.dao;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import com.pokemon.mongo.config.MongoConnection;
import org.bson.Document;

import java.util.List;

public class PokemonDAO {
    private final MongoCollection<Document> coleccion;

    public PokemonDAO() {
        MongoDatabase db = MongoConnection.getDatabase();
        this.coleccion = db.getCollection("pokemon");
    }
    public void crearColeccion() {
        MongoDatabase db = MongoConnection.getDatabase();
        db.getCollection("pokemon").drop(); // Limpia si existía de ejecuciones previas
        db.createCollection("pokemon");
        System.out.println("Colección 'pokemon' creada.");
    }
    public void inserirPokemon(String nome, List<String> tipo, int nivel, List<String> habilidades) {
        Document doc = new Document("nome", nome)
                .append("tipo", tipo)
                .append("nivel", nivel)
                .append("habilidades", habilidades);
        coleccion.insertOne(doc);
        System.out.println("Inserido Pokémon: " + nome);
    }
    public void lerPokemons() {
        System.out.println("\n--- LISTADO DE POKÉMON ---");
        for (Document doc : coleccion.find()) {
            System.out.println("Nome: " + doc.getString("nome") +
                    " | Tipo: " + doc.getList("tipo", String.class) +
                    " | Nivel: " + doc.getInteger("nivel") +
                    " | Habilidades: " + doc.getList("habilidades", String.class));
        }
    }
    public void modificarNivel(String nome, int novoNivel) {
        coleccion.updateOne(
                Filters.eq("nome", nome),
                Updates.set("nivel", novoNivel)
        );
        System.out.println("Actualizado nivel de " + nome + " a " + novoNivel);
    }
    public void borrarPokemon(String nome) {
        coleccion.deleteOne(Filters.eq("nome", nome));
        System.out.println("Borrado Pokémon: " + nome);
    }
}