package com.naturescope.controller;

import com.naturescope.dto.sighting.SightingRequestDto;
import com.naturescope.dto.sighting.SightingResponseDto;
import com.naturescope.entity.Sighting;
import com.naturescope.service.SightingService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/sightings")
public class SightingController {

    private final SightingService sightingService;

    public SightingController(
            SightingService sightingService) {

        this.sightingService = sightingService;
    }

    @PostMapping("/{speciesId}")
    public SightingResponseDto createSighting(
            @Valid @PathVariable Long speciesId,
            @Valid @RequestBody SightingRequestDto sighting) {

        return sightingService.addSighting(
                speciesId,
                sighting);
    }

    @GetMapping
    public Page<SightingResponseDto> getAllSightings(

            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "10")
            int size) {

        return sightingService
                .getAllSightings(page, size);
    }
    @GetMapping("/species/{speciesId}")
    public List<SightingResponseDto> getSpeciesBySightingById(@Valid @PathVariable Long speciesId){
        return sightingService.getSightingsBySpecies(speciesId);
    }

    @GetMapping("/{id}")
    public SightingResponseDto getSightingById(@Valid @PathVariable Long id){
        return sightingService.getSighting(id);
    }

    @GetMapping("/source/{source}")
    public List<SightingResponseDto> getSightingBySource(@Valid @PathVariable String source){
        return sightingService.getSightingsBySource(source);
    }
    @GetMapping("/date-range")
    public List<SightingResponseDto> getByDateRange(
            @RequestParam LocalDate start,
            @RequestParam LocalDate end) {

        return sightingService
                .getSightingsByDateRange(start, end);
    }
}