package com.example.HNR.Model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Document(collection = "mission")
@Data // Génère automatiquement getters, setters, toString, equals, hashCode
public class Mission {

    @Id
    private String idMission;

    private Date dateEnvoi; // Date envoi
    private String prefecture;
    private String  Commune;
    private String rapportPDF; // URL rapport PDF
    private String Userid; // ID créateur (référence User)
    private List<String> UserAssigned; // IDs utilisateurs assignés (références User)
    private String statut;
}