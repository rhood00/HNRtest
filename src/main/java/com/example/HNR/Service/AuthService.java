package com.example.HNR.Service;

import com.example.HNR.Model.User;
import com.example.HNR.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    // Authentification utilisateur
    public Optional<User> authenticate(String email, String password) {
        return userRepository.findByEmail(email)
                .filter(u -> passwordEncoder.matches(password, u.getPassword()));
    }

    // Inscription nouvel utilisateur
    public User register(User user) {
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new IllegalStateException("Un utilisateur avec cet email existe déjà");
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setCreatedAt(new Date());
        return userRepository.save(user);
    }

    // Changer mot de passe
    public void changePassword(String userId, String oldPw, String newPw) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("Utilisateur non trouvé"));

        if (!passwordEncoder.matches(oldPw, user.getPassword())) {
            throw new IllegalArgumentException("Ancien mot de passe incorrect");
        }
        user.setPassword(passwordEncoder.encode(newPw));
        userRepository.save(user);
    }

    // Réinitialiser mot de passe (admin)
    public void resetPassword(String userId, String newPw) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("Utilisateur non trouvé"));
        user.setPassword(passwordEncoder.encode(newPw));
        userRepository.save(user);
    }

    // Vérifier si email existe
    public boolean emailExists(String email) {
        return userRepository.existsByEmail(email);
    }
}
