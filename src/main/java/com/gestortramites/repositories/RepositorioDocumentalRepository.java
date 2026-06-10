package com.gestortramites.repositories;

import com.gestortramites.models.RepositorioDocumental;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RepositorioDocumentalRepository extends MongoRepository<RepositorioDocumental, String> {
    Optional<RepositorioDocumental> findByTramiteId(String tramiteId);
}
