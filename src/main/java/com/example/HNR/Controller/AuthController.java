package com.example.HNR.Controller;

import com.example.HNR.Config.JwtUtil;
import com.example.HNR.Model.User;
import com.example.HNR.Service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final JwtUtil jwtUtil;


    @PostMapping("/login") // Connexion( JWT + infos user)=
    public ResponseEntity<?> login(@RequestBody Map<String, String> credentials) {
        String email    = credentials.get("email");
        String password = credentials.get("password");

        Optional<User> user = authService.authenticate(email, password);
        if (user.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Email ou mot de passe incorrect");
        }
        String token = jwtUtil.generateToken(user.get());
        return ResponseEntity.ok(Map.of("token", token, "user", user.get()));
    }

    @PostMapping("/register") // Inscription user
    @ResponseStatus(HttpStatus.CREATED)
    public User register(@RequestBody User newUser) {
        return authService.register(newUser);
    }


    @PutMapping("/change-password") // Changer  mdp
    public ResponseEntity<?> changePassword(@RequestBody Map<String, String> body) {
        authService.changePassword(body.get("userId"), body.get("oldPassword"), body.get("newPassword"));
        return ResponseEntity.ok("Mot de passe changé avec succès");
    }

    @PutMapping("/reset-password") // Réinitialisation (admin)
    public ResponseEntity<?> resetPassword(@RequestBody Map<String, String> body) {
        authService.resetPassword(body.get("userId"), body.get("newPassword"));
        return ResponseEntity.ok("Mot de passe réinitialisé avec succès");
    }


    @GetMapping("/check-email/{email}") // Vérifie l'unicité de l'email
    public boolean checkEmail(@PathVariable String email) {
        return authService.emailExists(email);
    }}