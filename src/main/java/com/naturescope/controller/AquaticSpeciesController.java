package com.naturescope.controller;

import com.naturescope.dto.aquatic.AquaticSpeciesRequestDto;
import com.naturescope.dto.aquatic.AquaticSpeciesResponseDto;
import com.naturescope.entity.AquaticSpecies;
import com.naturescope.entity.enums.AquaticSpeciesType;
import com.naturescope.service.AquaticSpeciesService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/aquatic-species")
public class AquaticSpeciesController {

    private final AquaticSpeciesService service;

    public AquaticSpeciesController(
            AquaticSpeciesService service) {

        this.service = service;
    }

    @PostMapping("/{waterBodyId}")
    public AquaticSpeciesResponseDto createSpecies(
            @Valid @PathVariable Long waterBodyId,
            @Valid @RequestBody AquaticSpeciesRequestDto species) {

        return service.createSpecies(
                waterBodyId,
                species);
    }

    @GetMapping
    public List<AquaticSpeciesResponseDto> getAllSpecies() {
        return service.getAllSpecies();
    }

    @GetMapping("/{id}")
    public AquaticSpeciesResponseDto getSpeciesById(
            @PathVariable Long id) {

        return service.getSpeciesById(id);
    }

    @GetMapping("/type/{type}")
    public List<AquaticSpeciesResponseDto> getByType(
            @PathVariable AquaticSpeciesType type) {

        return service.getByType(type);
    }
}