package com.blogplatform.simpleblogplatform.config;

import com.blogplatform.simpleblogplatform.model.User;
import com.blogplatform.simpleblogplatform.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        if(!userRepository.findByUsername("admin").isPresent()){

            User adminUser = new User();

            adminUser.setUsername("admin");

            adminUser.setPassword(passwordEncoder.encode("password"));

            adminUser.setRole("ADMIN");

            userRepository.save(adminUser);

            System.out.println("Created default admin user with username 'admin' and password 'password'");
        }
    }
}
