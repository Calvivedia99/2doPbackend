package com.gestortramites.repositories;

import com.gestortramites.models.ExpedienteDigital;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ExpedienteDigitalRepository extends MongoRepository<ExpedienteDigital, String> {
    Optional<ExpedienteDigital> findByTramiteId(String tramiteId);
}
