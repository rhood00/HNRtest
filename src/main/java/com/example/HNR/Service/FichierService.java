package com.example.HNR.Service;

import com.example.HNR.Model.Fichier;
import com.example.HNR.Repository.FichierRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FichierService {

    private final FichierRepository fichierRepository;

    @Value("${hnr.upload-dir:uploads}")
    private String uploadDir;
    //Upload
    public Fichier uploadFile(MultipartFile file,
                              String entityType,
                              String entityId,
                              String uploadedBy) {

        try {
            /* 1. Créer le dossier si nécessaire */
            Path uploadPath = Paths.get(uploadDir);
            Files.createDirectories(uploadPath);

            /* 2. Nom unique + chemin complet */
            String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
            Path   filePath = uploadPath.resolve(fileName);

            /* 3. Copie physique (écrase si même nom) */
            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

            /* 4. Construire l’URL publique (servie par FichierController) */
            String url = "/api/fichiers/raw/" + fileName;

            /* 5. Persister l’entité */
            Fichier f = new Fichier();
            f.setFileName(file.getOriginalFilename());
            f.setFilePath(filePath.toString());
            f.setUrl(url);
            f.setContentType(file.getContentType());
            f.setSize(file.getSize());
            f.setUploadedAt(new Date());
            f.setUploadedBy(uploadedBy);
            f.setEntityType(entityType);
            f.setEntityId(entityId);

            return fichierRepository.save(f);

        } catch (IOException ex) {
            throw new RuntimeException("Échec d’upload : " + ex.getMessage(), ex);
        }
    }

    /* ------------------------------------------------------------------ */
    /*  CRUD simples                                                      */
    /* ------------------------------------------------------------------ */
    public Optional<Fichier> findById(String id)             { return fichierRepository.findById(id); }
    public List<Fichier>   findAll()                         { return fichierRepository.findAll(); }
    public List<Fichier>   searchByName(String name)         { return fichierRepository.findByFileNameContainingIgnoreCase(name); }

    public void deleteFile(String id) {
        Fichier f = fichierRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Fichier introuvable"));

        try {
            Files.deleteIfExists(Paths.get(f.getFilePath()));
            fichierRepository.delete(f);
        } catch (IOException ex) {
            throw new RuntimeException("Échec de suppression : " + ex.getMessage(), ex);
        }
    }
}
