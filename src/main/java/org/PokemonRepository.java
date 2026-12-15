package org;

import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface PokemonRepository extends MongoRepository<Pokemon, String> {


    List<Pokemon> findByIdAdestrador(String idAdestrador);

    List<Pokemon> findByNome(String nome);
}
