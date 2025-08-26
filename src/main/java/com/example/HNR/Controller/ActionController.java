package com.example.HNR.Controller;

import com.example.HNR.Model.Action;
import com.example.HNR.Model.TypeAction;
import com.example.HNR.Service.ActionService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api/actions") // opérations sur les actions terrain
@CrossOrigin("*")
@RequiredArgsConstructor
public class ActionController {

    private final ActionService service;


    @GetMapping // all actions
    public List<Action> all(){ return service.findAll(); }

    @GetMapping("/{id}") // Action par identifiant
    public ResponseEntity<Action> byId(@PathVariable String id){ return service.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }

    @GetMapping("/type/{t}") // Filtrer par type (DEMOLITION, AMENDE…)
    public List<Action> byType(@PathVariable TypeAction t){ return service.findByType(t); }

    @GetMapping("/douar/{d}") // Filtrer par douar
    public List<Action> byDouar(@PathVariable String d){ return service.findByDouar(d); }

    @GetMapping("/mission/{m}") // Filtrer par mission
    public List<Action> byMission(@PathVariable String m){ return service.findByMission(m); }

    @GetMapping("/utilisateur/{u}") // Filtrer par utilisateur
    public List<Action> byUser(@PathVariable String u){ return service.findByUtilisateur(u); }

    @GetMapping("/pv/{p}") // Filtrer par PV associé
    public List<Action> byPv(@PathVariable String p){ return service.findByPV(p); }

    @GetMapping("/prefecture/{pref}/commune/{commune}")
    public List<Action> byPrefAndCommune(@PathVariable String pref,
                                         @PathVariable String commune) {
        return service.findByPrefectureAndCommune(pref, commune);
    }

    @GetMapping("/periode") // Actions entre deux dates
    public List<Action> byPeriod(@RequestParam @DateTimeFormat(pattern="yyyy-MM-dd") Date start,
                                 @RequestParam @DateTimeFormat(pattern="yyyy-MM-dd") Date end){ return service.findByDateActionBetween(start,end); }

    @GetMapping("/douar/{id}/recent") // Actions récentes d'un douar
    public List<Action> recentByDouar(@PathVariable String id){ return service.findRecentActionsByDouar(id); }

    @GetMapping("/with-avis") // Actions avispréfecture
    public List<Action> withAvis(){ return service.findActionsWithAvisPrefecture(); }


    @PostMapping // Création d'une action
    @ResponseStatus(HttpStatus.CREATED)
    public Action create(@RequestBody Action a){ return service.createAction(a); }

    @PutMapping("/{id}") // Mise à jour
    public Action update(@PathVariable String id,@RequestBody Action patch){ return service.updateAction(id,patch); }

    @DeleteMapping("/{id}") // Suppression définitive
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String id){ service.deleteAction(id); }
}