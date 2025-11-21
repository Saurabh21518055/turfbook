package com.turfbook.repository;


import com.turfbook.model.OwnerTemp;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface OwnerTempRepository extends JpaRepository<OwnerTemp, Long> {
    Optional<OwnerTemp> findByEmail(String email);
}
