package com.example.lab14;

import com.example.lab14.model.User;
import com.example.lab14.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootTest
class Lab14ApplicationTests {

	@Autowired
	private UserRepository userRepository;

	@Test
	void contextLoads() {
	}

	@Test
	public void testCreateUsers() {
		BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

		// Usuario Admin
		User user1 = new User();
		user1.setUsername("usuario1");
		user1.setPassword(encoder.encode("1234"));
		user1.setRole("ROLE_ADMIN");
		userRepository.save(user1);

		// Usuario Regular
		User user2 = new User();
		user2.setUsername("usuario2");
		user2.setPassword(encoder.encode("1234"));
		user2.setRole("ROLE_USER");
		userRepository.save(user2);

		System.out.println("✓ Usuarios creados en la base de datos");
		System.out.println("  usuario1 - Rol: ROLE_ADMIN");
		System.out.println("  usuario2 - Rol: ROLE_USER");
	}
}

