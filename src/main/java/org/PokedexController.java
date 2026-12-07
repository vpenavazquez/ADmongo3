package org;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class PokedexController {

    @PostMapping("/insertar")
    public ResponseEntity<String> insertarPokemonYAdestrador(@RequestBody PokemonAdestradorDTO dto) {
        GestorMongo.insertarPokemonYAdestrador(dto);
        return ResponseEntity.ok("Insertados correctamente");
    }

    @GetMapping("/pokemon/{id}/adestrador")
    public ResponseEntity<Adestrador> getAdestradorDePokemon(@PathVariable String id) {
        Adestrador adestrador = GestorMongo.buscarAdestradorPorPokemonId(id);
        if (adestrador != null) {
            return ResponseEntity.ok(adestrador);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/pokemon/{id}")
    public ResponseEntity<Pokemon> getPokemonById(@PathVariable String id) {
        Pokemon pokemon = GestorMongo.buscarPokemonPorId(id);
        if (pokemon != null) {
            return ResponseEntity.ok(pokemon);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/adestrador/{id}")
    public ResponseEntity<Adestrador> getAdestradorById(@PathVariable String id) {
        Adestrador adestrador = GestorMongo.buscarAdestradorPorId(id);
        if (adestrador != null) {
            return ResponseEntity.ok(adestrador);
        }
        return ResponseEntity.notFound().build();
    }
}