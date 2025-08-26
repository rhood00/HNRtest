package com.example.HNR.Controller;

import com.example.HNR.Model.Fichier;
import com.example.HNR.Service.FichierService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@RestController
@RequestMapping("/api/fichiers") // gestion des fichiers (upload / download)
@RequiredArgsConstructor
public class FichierController {

    private final FichierService service;

    @PostMapping(value="/upload", consumes=MediaType.MULTIPART_FORM_DATA_VALUE) // Upload d'un fichier
    public ResponseEntity<Fichier> upload(@RequestPart("file") MultipartFile file,
                                          @RequestParam String entityType,
                                          @RequestParam String entityId,
                                          HttpServletRequest req){
        String userId = req.getUserPrincipal()!=null?req.getUserPrincipal().getName():"system";
        Fichier saved = service.uploadFile(file,entityType,entityId,userId);
        return ResponseEntity.created(URI.create("/api/fichiers/"+saved.getIdFile())).body(saved);
    }

    @GetMapping("/raw/{fileName:.+}") // Téléchargement fichier
    public ResponseEntity<Resource> raw(@PathVariable String fileName) throws Exception{
        Path path = Paths.get("uploads").resolve(fileName);
        Resource res = new UrlResource(path.toUri());
        if(!res.exists()) return ResponseEntity.notFound().build();
        MediaType media = MediaType.parseMediaType(Files.probeContentType(path));
        return ResponseEntity.ok().contentType(media).contentLength(Files.size(path)).body(res);
    }

    @GetMapping("/{id}") // Métadonnées par ID
    public ResponseEntity<Fichier> byId(@PathVariable String id){ return service.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }

    @GetMapping // Liste ci complète
    public List<Fichier> all(){ return service.findAll(); }

    @GetMapping("/search") // Recherche nomFichier
    public List<Fichier> search(@RequestParam("q") String q){ return service.searchByName(q); }

    @DeleteMapping("/{id}") // Suppression d'un fichier
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String id){ service.deleteFile(id); }
}