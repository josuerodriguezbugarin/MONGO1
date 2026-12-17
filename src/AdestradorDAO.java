package com.pokemon.mongo.dao;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import com.pokemon.mongo.config.MongoConnection;
import org.bson.Document;

public class AdestradorDAO {
    private final MongoCollection<Document> coleccion;

    public AdestradorDAO() {
        MongoDatabase db = MongoConnection.getDatabase();
        this.coleccion = db.getCollection("adestrador");
    }
    public void crearColeccion() {
        MongoDatabase db = MongoConnection.getDatabase();
        db.getCollection("adestrador").drop();
        db.createCollection("adestrador");
        System.out.println("Colección 'adestrador' creada.");
    }
    public void inserirAdestrador(String nome, int idade, String cidade) {
        Document doc = new Document("nome", nome)
                .append("idade", idade)
                .append("cidade", cidade);
        coleccion.insertOne(doc);
        System.out.println("Inserido Adestrador: " + nome);
    }
    public void lerAdestradores() {
        System.out.println("\n--- LISTADO DE ADESTRADORES ---");
        for (Document doc : coleccion.find()) {
            System.out.println("Nome: " + doc.getString("nome") +
                    " | Idade: " + doc.getInteger("idade") +
                    " | Cidade: " + doc.getString("cidade"));
        }
    }
    public void modificarCidade(String nome, String novaCidade) {
        coleccion.updateOne(
                Filters.eq("nome", nome),
                Updates.set("cidade", novaCidade)
        );
        System.out.println("Actualizada cidade de " + nome + " a " + novaCidade);
    }
    public void borrarAdestrador(String nome) {
        coleccion.deleteOne(Filters.eq("nome", nome));
        System.out.println("Borrado Adestrador: " + nome);
    }
}