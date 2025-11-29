package com.example.lab14.controller;

import com.example.lab14.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.HashMap;
import java.util.Map;

@RestController
public class DiagnosticController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/api/diagnose")
    public Map<String, Object> diagnose() {
        Map<String, Object> result = new HashMap<>();
        result.put("total_users", userRepository.count());
        result.put("users", userRepository.findAll().stream().map(u -> {
            Map<String, Object> user = new HashMap<>();
            user.put("id", u.getId());
            user.put("username", u.getUsername());
            user.put("password_hash", u.getPassword().substring(0, Math.min(20, u.getPassword().length())) + "...");
            user.put("role", u.getRole());
            return user;
        }).toList());
        result.put("message", "Si ves esto, la BD está conectada y los usuarios deberían estar cargados.");
        return result;
    }
}
