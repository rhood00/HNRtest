package com.example.HNR.Model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;

@Document("fichier")
@Data
public class Fichier {

    @Id
    private String idFile;

    private String  fileName;        // nom d’origine
    private String  filePath;        // chemin local ou S3 key
    private String  url;             // /api/fichiers/raw/<fileName>
    private String  contentType;     // image/jpeg, application/pdf…
    private long    size;            // octets
    private Date    uploadedAt;

    private String  uploadedBy;      // id User
    private String  entityType;      // "CHANGEMENT"
    private String  entityId;
}
