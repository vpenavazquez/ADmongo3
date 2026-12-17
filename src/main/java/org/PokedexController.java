package org;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class PokedexController {

    @Autowired
    private PokemonRepository pokemonRepository;

    @Autowired
    private MongoTemplate mongoTemplate;

    @PostMapping("/insertar")
    public ResponseEntity<String> insertarPokemonYAdestrador(@RequestBody PokemonAdestradorDTO dto) {
        Adestrador adestrador = dto.getAdestrador();
        Pokemon pokemon = dto.getPokemon();

        if (adestrador.getId() == null || adestrador.getId().isEmpty()) {
            adestrador.setId(UUID.randomUUID().toString());
        }
        if (pokemon.getId() == null || pokemon.getId().isEmpty()) {
            pokemon.setId(UUID.randomUUID().toString());
        }

        pokemon.setIdAdestrador(adestrador.getId());

        mongoTemplate.save(adestrador);
        pokemonRepository.save(pokemon);

        return ResponseEntity.ok("Insertados correctamente");
    }

    @GetMapping("/pokemon/{id}")
    public ResponseEntity<Pokemon> getPokemonById(@PathVariable String id) {
        Optional<Pokemon> pokemonOpt = pokemonRepository.findById(id);
        if (pokemonOpt.isPresent()) {
            return ResponseEntity.ok(pokemonOpt.get());
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/pokemon/{id}/adestrador")
    public ResponseEntity<Adestrador> getAdestradorDePokemon(@PathVariable String id) {
        Optional<Pokemon> pokemonOpt = pokemonRepository.findById(id);
        if (pokemonOpt.isPresent()) {
            String idAdestrador = pokemonOpt.get().getIdAdestrador();
            if (idAdestrador != null) {
                Adestrador adestrador = mongoTemplate.findById(idAdestrador, Adestrador.class);
                if (adestrador != null) {
                    return ResponseEntity.ok(adestrador);
                }
            }
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/adestrador/{id}")
    public ResponseEntity<Adestrador> getAdestradorById(@PathVariable String id) {
        Adestrador adestrador = mongoTemplate.findById(id, Adestrador.class);
        if (adestrador != null) {
            return ResponseEntity.ok(adestrador);
        }
        return ResponseEntity.notFound().build();
    }
}