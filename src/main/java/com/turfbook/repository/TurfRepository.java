package com.turfbook.repository;

import com.turfbook.model.Owner;
import com.turfbook.model.Turf;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TurfRepository extends JpaRepository<Turf, Long> {

    // Get all turfs by owner
    List<Turf> findByOwner(Owner owner);

    // Get active turfs only
    List<Turf> findByIsActiveTrue();

    // Search turfs by city
    List<Turf> findByCityIgnoreCase(String city);

    // Search turfs by area
    List<Turf> findByAreaIgnoreCase(String area);

    // Optional: search by state
    List<Turf> findByStateIgnoreCase(String state);

	List<Turf> findByIsActive(boolean b);
	
	List<Turf> findByIsActive(Boolean isActive);
	
	Optional<Turf> findById(Long id);

}
