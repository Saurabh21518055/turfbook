package com.turfbook.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.turfbook.model.Slot;
import com.turfbook.repository.SlotRepository;

@Service
public class SlotService {
	@Autowired 
	SlotRepository slotRepository;
	public Slot getSlotById(Long slotId) {
	    return slotRepository.findById(slotId)
	            .orElseThrow(() -> new RuntimeException("Slot not found"));
	}

	public Slot saveSlot(Slot slot) {
	    return slotRepository.save(slot);
	}

}