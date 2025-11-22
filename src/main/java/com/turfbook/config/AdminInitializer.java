package com.turfbook.config; // Package where this class is stored

import com.turfbook.model.Admin; // Import Admin entity
import com.turfbook.repository.AdminRepository; // Import Admin repository for DB operations
import org.springframework.beans.factory.annotation.Autowired; // Allows Spring to inject dependencies
import org.springframework.context.annotation.Configuration; // Marks this class as configuration
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder; // Used to encrypt passwords

import jakarta.annotation.PostConstruct; // Runs method after app starts

@Configuration // Declares this as a Spring configuration class
public class AdminInitializer {

    @Autowired // Injects AdminRepository automatically
    private AdminRepository adminRepo;

    @Autowired // Injects password encoder automatically
    private BCryptPasswordEncoder passwordEncoder;

    @PostConstruct // Runs this method when the application starts
    public void createDefaultAdmin() {
        if (adminRepo.count() == 0) { // If no admin exists in the database
            Admin admin = new Admin(); // Create new admin object
            admin.setEmail("ahermunna9@gmail.com"); // Set default admin email
            admin.setPasswordHash(passwordEncoder.encode("munna@123")); // Encrypt and set default password
            adminRepo.save(admin); // Save admin to the database

//            System.out.println("⭐ Default Admin Created: admin@gmail.com / admin123"); // Print confirmation
        }
    }
}
