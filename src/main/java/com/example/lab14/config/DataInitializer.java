package com.example.lab14.config;

import com.example.lab14.model.User;
import com.example.lab14.repository.UserRepository;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    public ApplicationRunner initializeData(UserRepository userRepository) {
        return args -> {
            // Verificar si ya existen usuarios
            if (userRepository.count() == 0) {
                BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

                // Crear usuario ADMIN
                User admin = new User();
                admin.setUsername("usuario1");
                admin.setPassword(encoder.encode("1234"));
                admin.setRole("ROLE_ADMIN");
                userRepository.save(admin);

                // Crear usuario regular
                User user = new User();
                user.setUsername("usuario2");
                user.setPassword(encoder.encode("1234"));
                user.setRole("ROLE_USER");
                userRepository.save(user);

                System.out.println("\n✓ Usuarios inicializados en la BD:");
                System.out.println("  usuario1 - Password: 1234 - Rol: ROLE_ADMIN");
                System.out.println("  usuario2 - Password: 1234 - Rol: ROLE_USER\n");
            }
        };
    }
}
