package org;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        GestorMongo.crearColecciones();

        GestorMongo.insertarAdestrador("Ash Ketchum", 10, "Pueblo Paleta");
        GestorMongo.insertarAdestrador("Misty", 12, "Ciudad Celeste");

        GestorMongo.insertarPokemon(
                "Pikachu",
                List.of("Eléctrico"),
                25,
                List.of("Impactrueno", "Ataque Rápido", "Rayo")
        );
        GestorMongo.insertarPokemon(
                "Charizard",
                List.of("Fuego", "Volador"),
                36,
                List.of("Lanzallamas", "Vuelo", "Giro Fuego")
        );

        System.out.println("--- ADESTRADORES ---");
        GestorMongo.lerAdestradores();

        System.out.println("--- POKEMONS INICIALES ---");
        GestorMongo.lerPokemons();

        GestorMongo.modificarNivelPokemon("Pikachu", 30);

        System.out.println("--- POKEMONS TRAS MODIFICAR NIVEL ---");
        GestorMongo.lerPokemons();

        GestorMongo.borrarPokemon("Charizard");

        System.out.println("--- POKEMONS TRAS BORRAR ---");
        GestorMongo.lerPokemons();

        ConexionMongo.cerrarConexion();
    }
}