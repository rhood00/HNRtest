package com.example.HNR.Repository;

import com.example.HNR.Model.Fichier;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface FichierRepository
        extends MongoRepository<Fichier, String> {

    List<Fichier> findByFileNameContainingIgnoreCase(String fileName);
}