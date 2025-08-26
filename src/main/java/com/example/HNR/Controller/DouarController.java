package com.example.HNR.Controller;

import com.example.HNR.Model.Douar;
import com.example.HNR.Model.StatutDouar;
import com.example.HNR.Service.DouarService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/douars")
@CrossOrigin("*")
@RequiredArgsConstructor
public class DouarController {

    private final DouarService service;


    @GetMapping // Liste all
    public List<Douar> all() { return service.findAll(); }

    @GetMapping("/{id}") // Douar par Id
    public ResponseEntity<Douar> byId(@PathVariable String id) {
        return service.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/nom/{nom}") // Douar par nom
    public ResponseEntity<Douar> byNom(@PathVariable String nom) {
        return service.findByNom(nom).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/statut/{statut}") // Filtrer par statut
    public List<Douar> byStatut(@PathVariable StatutDouar statut) { return service.findByStatut(statut); }

    @GetMapping("/prefecture/{pref}") // Filtrer par préfecture
    public List<Douar> byPref(@PathVariable String pref) { return service.findByPrefecture(pref); }

    @GetMapping("/count/prefecture/{p}/commune/{c}")
    public long countByLocation(@PathVariable String p,
                                @PathVariable String c) {
        return service.countByPrefAndCommune(p, c);
    }
    
    @GetMapping("/mission/{missionId}") // Douars liés à une mission
    public List<Douar> byMission(@PathVariable String missionId) { return service.findByMission(missionId); }

    @GetMapping("/with-actions") // Douars ayant des actions
    public List<Douar> withActions() { return service.findDouarsWithActions(); }


    @PostMapping // Création
    @ResponseStatus(HttpStatus.CREATED)
    public Douar create(@RequestBody Douar d) { return service.createDouar(d); }

    @PutMapping("/{id}") // Mise à jour
    public Douar update(@PathVariable String id, @RequestBody Douar patch) { return service.updateDouar(id, patch); }

    @DeleteMapping("/{id}") // Suppression
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String id) { service.deleteDouar(id); }
}