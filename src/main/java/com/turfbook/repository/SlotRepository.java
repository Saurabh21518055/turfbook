package com.turfbook.repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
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
}
