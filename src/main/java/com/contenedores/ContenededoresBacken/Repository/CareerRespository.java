package com.contenedores.ContenededoresBacken.Repository;

import com.contenedores.ContenededoresBacken.Entity.Career;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CareerRespository extends MongoRepository<Career, String> {
}
