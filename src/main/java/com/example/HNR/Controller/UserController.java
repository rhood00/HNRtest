package com.example.HNR.Controller;

import com.example.HNR.Model.Role;
import com.example.HNR.Model.User;
import com.example.HNR.Service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin("*")
@RequiredArgsConstructor
public class UserController {

    private final UserService service;


    @GetMapping // ALL utilisateurs
    public List<User> all() { return service.findAll(); }

    @GetMapping("/{id}") // Par ID
    public ResponseEntity<User> byId(@PathVariable String id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/email/{email}") // Par email
    public ResponseEntity<User> byEmail(@PathVariable String email) {
        return service.findByEmail(email)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/role/{role}") // Filtrer par rôle
    public List<User> byRole(@PathVariable Role role) {
        return service.findByRole(role);
    }

    @GetMapping("/prefecture/{pref}")          // filtre par préfecture
    public List<User> byPrefecture(@PathVariable String pref) {
        return service.findByPrefecture(pref);
    }

    @GetMapping("/commune/{com}")              // filtre par commune
    public List<User> byCommune(@PathVariable String com) {
        return service.findByCommune(com);
    }

    @GetMapping("/search") // Recherche par nom (contient, ignore case)
    public List<User> search(@RequestParam("q") String name) {
        return service.searchByName(name);
    }

    @GetMapping("/stats/count-role/{role}") // Compter par rôle
    public long countByRole(@PathVariable Role role) {
        return service.countByRole(role);
    }


    @PostMapping // Création d'un utilisateur
    @ResponseStatus(HttpStatus.CREATED)
    public User create(@RequestBody User u) { return service.createUser(u); }

    @PutMapping("/{id}") // Mise à jour complète / partielle
    public User update(@PathVariable String id, @RequestBody User u) { return service.updateUser(id, u); }

    @DeleteMapping("/{id}") // Suppression définitive
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String id) { service.deleteUser(id); }

    @PutMapping("/{id}/password") // Changer mot de passe (admin)
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void changePassword(@PathVariable String id, @RequestBody String newPw) {
        service.changePassword(id, newPw);
    }
}
