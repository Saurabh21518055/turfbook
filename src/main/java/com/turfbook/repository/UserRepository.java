package com.turfbook.repository;


import com.turfbook.model.User; // Imports the User entity class to be managed by this repository
import org.springframework.data.jpa.repository.JpaRepository; // Imports Spring Data JPA base repository interface
import java.util.Optional; // Imports Optional for handling possible null return values safely

/**
 * Repository interface for User entity.
 * Spring Data JPA automatically implements CRUD operations.
 */
public interface UserRepository extends JpaRepository<User, Long> { // Extends JpaRepository to inherit CRUD and query methods for User with primary key type Long

    /**
     * Finds a user by their unique email.
     * Returns an Optional<User> to handle cases where no user is found.
     */
    Optional<User> findByEmail(String email); // Custom query method derived from method name — implemented automatically by Spring Data JPA
}

