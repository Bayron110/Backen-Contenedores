package com.contenedores.ContenededoresBacken.Repository;

import com.contenedores.ContenededoresBacken.Entity.docentes;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface docentesRepository  extends MongoRepository<docentes, String> {
    List<docentes> findByCarreraId(String carreraId);

    docentes findTopByOrderBySecuenciaDesc();
}
