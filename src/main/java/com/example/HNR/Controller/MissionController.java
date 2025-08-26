package com.example.HNR.Controller;

import com.example.HNR.Model.Mission;
import com.example.HNR.Service.MissionService;
import jakarta.validation.Valid; // Spring Boot 3 → Jakarta Validation API
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api/missions") // gestion des missions terrain
@CrossOrigin("*")
@RequiredArgsConstructor
public class MissionController {

    private final MissionService missionService;


    @GetMapping // Retourne toutes les missions
    public List<Mission> all() { return missionService.findAll(); }

    @GetMapping("/{id}") // Récupérer une mission par ID
    public ResponseEntity<Mission> byId(@PathVariable String id) {
        return missionService.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/creator/{uid}") // Mission Par créateur
    public List<Mission> byCreator(@PathVariable String uid) { return missionService.findByCreateur(uid); }

    @GetMapping("/prefecture/{p}") // Missions Par préfecture
    public List<Mission> byPref(@PathVariable String p) { return missionService.findByPrefecture(p); }

    @GetMapping("/commune/{c}") // Missions Par commune
    public List<Mission> byCommune(@PathVariable String c) { return missionService.findByCommune(c); }

    @GetMapping("/assigned/{uid}") // Missions où l'utilisateur est assigné
    public List<Mission> byAssigned(@PathVariable String uid) { return missionService.findByUtilisateurAssigne(uid); }

    @GetMapping("/period") // Missions envoyées sur une période
    public List<Mission> between(@RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date from,
                                 @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date to) {
        return missionService.findByDateEnvoiBetween(from, to);
    }

    @GetMapping("/recent") //Mission dan 30 derniers jours
    public List<Mission> recent() { return missionService.findRecentMissions(); }



    @PostMapping // Création de mission
    @ResponseStatus(HttpStatus.CREATED)
    public Mission create(@Valid @RequestBody Mission m) { return missionService.createMission(m); }

    @PutMapping("/{id}") // Mise à jour
    public Mission update(@PathVariable String id, @RequestBody Mission p) { return missionService.updateMission(id, p); }

    @DeleteMapping("/{id}") // Suppression
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String id) { missionService.deleteMission(id); }


    @PutMapping("/{id}/assign/{uid}") // Assigner un utilisateur
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void assign(@PathVariable String id, @PathVariable String uid){ missionService.assignUserToMission(id, uid); }

    @PutMapping("/{id}/unassign/{uid}") // Retirer un utilisateur
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void unassign(@PathVariable String id, @PathVariable String uid){ missionService.removeUserFromMission(id, uid); }
}