package com.turfbook.repository;

import com.turfbook.model.Turf;
import com.turfbook.model.TurfImage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TurfImageRepository extends JpaRepository<TurfImage, Long> {

    // Get all images for a turf
    List<TurfImage> findByTurf(Turf turf);

    // Delete images for a turf
    void deleteByTurf(Turf turf);
    
    List<TurfImage> findByTurf_TurfId(Long turfId);
}
