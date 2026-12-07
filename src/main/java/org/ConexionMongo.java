package org;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

public class ConexionMongo {


    private static final String URI = "mongodb://localhost:27017";
    private static final String NOMBRE_BD = "pokedex";


    private static MongoClient mongoClient = null;

    public static MongoDatabase getDatabase() {

        if (mongoClient == null) {
            mongoClient = MongoClients.create(URI);
        }

        return mongoClient.getDatabase(NOMBRE_BD);
    }

    public static void cerrarConexion() {

        if (mongoClient != null) {
            mongoClient.close();
            mongoClient = null;
        }
    }
}

