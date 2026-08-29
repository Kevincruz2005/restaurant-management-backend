package com.sqrock.restaurant.config;

import com.sqrock.restaurant.enums.Role;
import com.sqrock.restaurant.entity.User;
import com.sqrock.restaurant.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
@Slf4j
public class AdminSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${admin.seed.password}")
    private String adminPassword;

    @Override
    public void run(String... args) throws Exception {
        Optional<User> adminOpt = userRepository.findByEmail("admin@restaurant.com");

        if (adminOpt.isEmpty()) {
            User admin = new User();
            admin.setName("Restaurant Owner");
            admin.setEmail("admin@restaurant.com");
            admin.setPassword(passwordEncoder.encode(adminPassword));
            admin.setRole(Role.ADMIN);

            userRepository.save(admin);
            log.info("Admin user seeded: admin@restaurant.com");
        } else {
            User admin = adminOpt.get();
            admin.setPassword(passwordEncoder.encode(adminPassword));
            userRepository.save(admin);
            log.info("Admin user already exists. Password rotated successfully.");
        }
    }
}
