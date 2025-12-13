package com.turfbook.repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.turfbook.model.Owner;
import com.turfbook.model.Slot;
import com.turfbook.model.Turf;

@Repository
public interface SlotRepository extends JpaRepository<Slot, Long> {
	 List<Slot> findByTurf_TurfId(Long turfId);
//
//	 List<Slot> findByTurf_TurfIdAndSlotDate(Long turfId, LocalDate slotDate);
////	List<Slot> findByTurfIdAndSlotDate(Long turfId, LocalDate date);
///
	 
//	     List<Slot> findByTurf_TurfId(Long turfId);
	 List<Slot> findByTurf(Turf turf);
	     List<Slot> findByTurf_TurfIdAndSlotDate(Long turfId, LocalDate slotDate);
//	     List<Slot> findByTurf_TurfIdAndSlotDate(Long turfId, LocalDate slotDate);

		Optional<Owner> findByTurf_Owner_OwnerId(Long ownerId);

		List<Slot> findByTurfAndSlotDateAfter(Turf turf, LocalDate minusDays);

		boolean existsByTurfAndSlotDateAndStartTime(Turf turf, LocalDate date, LocalTime current);

		@Query("SELECT MAX(s.slotDate) FROM Slot s WHERE s.turf.turfId = :turfId")
		Optional<LocalDate> findLastSlotDateByTurf(@Param("turfId") Long turfId);
		
		@Query("SELECT s FROM Slot s WHERE s.turf.id = :turfId AND s.slotType = :slotType AND s.slotDate = :slotDate")
		    List<Slot> findSlotsByTurfIdAndTypeAndDate(@Param("turfId") Long turfId, @Param("slotType") String slotType, @Param("slotDate") LocalDate slotDate);
		    

		

		     @Query("SELECT s FROM Slot s WHERE s.turf.turfId = :turfId AND s.slotType = :slotType")
		     List<Slot> findSlotsByTurfIdAndSlotType(@Param("turfId") Long turfId,
		                                            @Param("slotType") String slotType);

		     //--new 
		   
		     // Find slot by turf, date, and start time
		     Optional<Slot> findByTurfAndSlotDateAndStartTime(Turf turf, LocalDate slotDate, LocalTime startTime);

		     
}
		
