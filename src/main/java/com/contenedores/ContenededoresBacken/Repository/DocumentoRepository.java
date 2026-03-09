package com.contenedores.ContenededoresBacken.Repository;

import com.contenedores.ContenededoresBacken.Entity.Documento;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface DocumentoRepository extends MongoRepository<Documento, String> {
}
