package org;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import org.bson.Document;

import java.util.List;
import java.util.UUID;

public class GestorMongo {

    public static void crearColecciones() {
        MongoDatabase db = ConexionMongo.getDatabase();
        try {
            db.createCollection("Pokemon");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        try {
            db.createCollection("Adestrador");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void insertarAdestrador(String nome, int idade, String cidade) {
        MongoDatabase db = ConexionMongo.getDatabase();
        try {
            MongoCollection<Document> coleccion = db.getCollection("Adestrador");
            Document doc = new Document()
                    .append("id", UUID.randomUUID().toString())
                    .append("nome", nome)
                    .append("idade", idade)
                    .append("cidade", cidade);
            coleccion.insertOne(doc);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void insertarPokemon(String nome, List<String> tipo, int nivel, List<String> habilidades) {
        MongoDatabase db = ConexionMongo.getDatabase();
        try {
            MongoCollection<Document> coleccion = db.getCollection("Pokemon");
            Document doc = new Document()
                    .append("id", UUID.randomUUID().toString())
                    .append("nome", nome)
                    .append("tipo", tipo)
                    .append("nivel", nivel)
                    .append("habilidades", habilidades);
            coleccion.insertOne(doc);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void lerPokemons() {
        MongoDatabase db = ConexionMongo.getDatabase();
        try {
            MongoCollection<Document> coleccion = db.getCollection("Pokemon");
            for (Document doc : coleccion.find()) {
                System.out.println(doc.toJson());
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void lerAdestradores() {
        MongoDatabase db = ConexionMongo.getDatabase();
        try {
            MongoCollection<Document> coleccion = db.getCollection("Adestrador");
            for (Document doc : coleccion.find()) {
                System.out.println(doc.toJson());
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void modificarNivelPokemon(String nome, int novoNivel) {
        MongoDatabase db = ConexionMongo.getDatabase();
        try {
            MongoCollection<Document> coleccion = db.getCollection("Pokemon");
            coleccion.updateOne(Filters.eq("nome", nome), Updates.set("nivel", novoNivel));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void borrarPokemon(String nome) {
        MongoDatabase db = ConexionMongo.getDatabase();
        try {
            MongoCollection<Document> coleccion = db.getCollection("Pokemon");
            coleccion.deleteOne(Filters.eq("nome", nome));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void insertarPokemonYAdestrador(PokemonAdestradorDTO dto) {
        MongoDatabase db = ConexionMongo.getDatabase();
        try {
            Adestrador adestrador = dto.getAdestrador();
            Pokemon pokemon = dto.getPokemon();

            if (adestrador.getId() == null || adestrador.getId().isEmpty()) {
                adestrador.setId(UUID.randomUUID().toString());
            }
            if (pokemon.getId() == null || pokemon.getId().isEmpty()) {
                pokemon.setId(UUID.randomUUID().toString());
            }
            pokemon.setIdAdestrador(adestrador.getId());

            MongoCollection<Document> coleccionAdestrador = db.getCollection("Adestrador");
            Document docAdestrador = new Document()
                    .append("id", adestrador.getId())
                    .append("nome", adestrador.getNome())
                    .append("idade", adestrador.getIdade())
                    .append("cidade", adestrador.getCidade());
            coleccionAdestrador.insertOne(docAdestrador);

            MongoCollection<Document> coleccionPokemon = db.getCollection("Pokemon");
            Document docPokemon = new Document()
                    .append("id", pokemon.getId())
                    .append("nome", pokemon.getNome())
                    .append("tipo", pokemon.getTipo())
                    .append("nivel", pokemon.getNivel())
                    .append("habilidades", pokemon.getHabilidades())
                    .append("idAdestrador", pokemon.getIdAdestrador());
            coleccionPokemon.insertOne(docPokemon);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static Adestrador buscarAdestradorPorId(String id) {
        MongoDatabase db = ConexionMongo.getDatabase();
        try {
            MongoCollection<Document> coleccion = db.getCollection("Adestrador");
            Document doc = coleccion.find(Filters.eq("id", id)).first();

            if (doc != null) {
                return new Adestrador(
                        doc.getString("id"),
                        doc.getString("nome"),
                        doc.getInteger("idade"),
                        doc.getString("cidade")
                );
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    public static Pokemon buscarPokemonPorId(String id) {
        MongoDatabase db = ConexionMongo.getDatabase();
        try {
            MongoCollection<Document> coleccion = db.getCollection("Pokemon");
            Document doc = coleccion.find(Filters.eq("id", id)).first();

            if (doc != null) {
                return new Pokemon(
                        doc.getString("id"),
                        doc.getString("nome"),
                        doc.getList("tipo", String.class),
                        doc.getInteger("nivel"),
                        doc.getList("habilidades", String.class),
                        doc.getString("idAdestrador")
                );
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return null;
    }

    public static Adestrador buscarAdestradorPorPokemonId(String idPokemon) {
        Pokemon pokemon = buscarPokemonPorId(idPokemon);
        if (pokemon != null && pokemon.getIdAdestrador() != null) {
            return buscarAdestradorPorId(pokemon.getIdAdestrador());
        }
        return null;
    }
}