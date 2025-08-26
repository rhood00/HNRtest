package com.example.HNR.Controller;

import com.example.HNR.Model.PV;
import com.example.HNR.Service.PVService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pvs")          // gestion des PV
@CrossOrigin("*")
@RequiredArgsConstructor
public class PVController {

    private final PVService service;


    @GetMapping                         // All PV
    public List<PV> all() { return service.findAll(); }

    @GetMapping("/{id}")                // PV par id
    public ResponseEntity<PV> byId(@PathVariable String id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }




    @PostMapping                        // Création d’un PV
    @ResponseStatus(HttpStatus.CREATED)
    public PV create(@RequestBody PV pv) {
        return service.createPV(pv);
    }

    @PutMapping("/{id}")                // Mise à jour
    public PV update(@PathVariable String id,
                     @RequestBody PV pv) {
        return service.updatePV(id, pv);
    }

    @DeleteMapping("/{id}")             // Suppression
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String id) {
        service.deletePV(id);
    }
}
