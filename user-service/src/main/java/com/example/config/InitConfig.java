package com.example.config;

import com.example.model.User;
import com.example.repository.UserRepository;
import lombok.experimental.NonFinal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class InitConfig {
    // create initial data if needed
    @Autowired
    PasswordEncoder passwordEncoder;
    @NonFinal
    private String ADMIN_USER_NAME = "admin@gmail.com";

    @NonFinal
    private String ADMIN_USER_PASS = "admin";
    @Bean
    public ApplicationRunner applicationRunner (UserRepository userRepository)
    {
        return args -> {
            if(userRepository.findByEmail(ADMIN_USER_NAME).isEmpty()) {
                User admin = userRepository.save(
                        User.builder()
                                .email(ADMIN_USER_NAME)
                                .password(passwordEncoder.encode(ADMIN_USER_PASS))
                                .role("ADMIN")
                                .build()
                );
            }
        };
    }
}
