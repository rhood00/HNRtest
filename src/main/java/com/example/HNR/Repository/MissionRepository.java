package com.example.HNR.Repository;

import com.example.HNR.Model.Mission;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface MissionRepository extends MongoRepository<Mission, String> {


    // Créateur
    List<Mission> findByUserid(String userid);

    // Préfecture
    List<Mission> findByPrefecture(String prefecture);

    // Commune
    List<Mission> findByCommune(String Commune);          // ← même casse que dans le modèle

    // Utilisateur assigné (liste)
    @Query("{'UserAssigned': ?0}")
    List<Mission> findByUserAssigned(String userId);

    // Période d’envoi
    List<Mission> findByDateEnvoiBetween(Date startDate, Date endDate);

    // Missions depuis une date donnée
    List<Mission> findByDateEnvoiAfter(Date date);

    // Missions ayant un rapport PDF
    @Query("{'rapportPDF': {$ne: null}}")
    List<Mission> findByRapportPDFNotNull();

    /* ---------- STATS ---------- */

    long countByStatut(String statut);
}
