package com.example.HNR.Model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Data;

import java.util.Date;

@Document("changement")
@Data
public class Changement {
    @Id
    private String codeChangement;
    private TypeExtension type;              // EXTENSION_HORIZONTALE | EXTENSION_VERTICAL
    private Date dateBefore;
    private String photoBefore;                // URL
    private String photoAfter;                // URL
    private String douarId;
    private Date dateAfter;

    private double surface;
}