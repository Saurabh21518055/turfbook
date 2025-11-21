package com.turfbook.config;

import org.springframework.context.annotation.Bean; // Import for defining a Spring Bean
import org.springframework.context.annotation.Configuration; // Import to mark this class as a configuration class
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder; // Import for password encoder

/**
 * Global configuration class.
 * Provides application-level beans such as password encoder.
 */
@Configuration // Marks this class as a Spring configuration class
public class AppConfig { // Class declaration

    /**
     * BCryptPasswordEncoder bean used for secure password hashing.
     * This will be auto-injected wherever required using @Autowired.
     */
    @Bean // Declares this method returns a Spring-managed bean
    public BCryptPasswordEncoder passwordEncoder() { // Method to create and return BCryptPasswordEncoder
        return new BCryptPasswordEncoder(); // Returns a new instance of BCryptPasswordEncoder
    }
}