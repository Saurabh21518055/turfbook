package com.turfbook.controller;

import com.turfbook.dto.TurfDTO;
import com.turfbook.dto.TurfDetailsDTO;
import com.turfbook.service.TurfService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/turfs")
public class TurfController {

    @Autowired
    private TurfService turfService;

    @GetMapping("/approved")
    public List<TurfDTO> getApprovedTurfs() {
        return turfService.getAllApprovedTurfs();
    }
    @GetMapping("/{id}")
    public TurfDetailsDTO getTurfDetails(@PathVariable Long id) {
    	System.out.println("apu hitt suscee");
        return turfService.getTurfById(id);
    }

}
