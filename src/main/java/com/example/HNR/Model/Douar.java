package com.example.HNR.Model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Data;

import java.util.List;

@Document(collection = "douar")
@Data
public class Douar {

    @Id
    private String douarId; // ID MongoDB

    private String nom;
    private StatutDouar statut;
    private String prefecture;
    private String  Commune;
    private List<String> visites; // IDs des visites (références Mission)
    private String idMission; // ID mission associée (référence Mission)
    private List<String> changements; // IDs changements (références Change)
    private List<String> actions; // IDs actions (références Action)
}
