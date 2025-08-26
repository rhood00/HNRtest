package com.example.HNR.Controller;

import com.example.HNR.Model.Changement;
import com.example.HNR.Model.TypeExtension;
import com.example.HNR.Service.ChangementService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/changements")
@CrossOrigin("*")
@RequiredArgsConstructor
public class ChangementController {

    private final ChangementService service;


    @GetMapping // alll changements
    public List<Changement> all(){ return service.findAll(); }

    @GetMapping("/{id}") //Change Par ID
    public ResponseEntity<Changement> byId(@PathVariable String id){ return service.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }

    @GetMapping("/type/{t}") //Chang Par type d'extension
    public List<Changement> byType(@PathVariable TypeExtension t){ return service.findByType(t); }

    @GetMapping("/douar/{d}") // Change Par douar
    public List<Changement> byDouar(@PathVariable String d){ return service.findByDouar(d); }

    @GetMapping("/surface/{s}") // Surface minimale
    public List<Changement> bySurface(@PathVariable double s){ return service.findBySurfaceGreaterThanEqual(s); }

    @GetMapping("/with-photos") // Changements avec photos avant/après
    public List<Changement> withPhotos(){ return service.findChangementsWithBothPhotos(); }

    @GetMapping("/douar/{id}/surface-total") // Surface totale d'un douar
    public double totalSurface(@PathVariable String id){ return service.getTotalSurfaceByDouar(id); }


    @PostMapping // Création
    @ResponseStatus(HttpStatus.CREATED)
    public Changement create(@RequestBody Changement c){ return service.createChangement(c); }

    @PutMapping("/{id}") // Mise à jour
    public Changement update(@PathVariable String id,@RequestBody Changement patch){ return service.updateChangement(id,patch); }

    @DeleteMapping("/{id}") // Suppression
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String id){ service.deleteChangement(id); }

    @GetMapping("/count/type/{t}") // Compter par type
    public long count(@PathVariable TypeExtension t){ return service.countByType(t); }
}