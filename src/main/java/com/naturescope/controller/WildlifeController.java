package com.naturescope.controller;

import com.naturescope.dto.species.SpeciesRequestDto;
import com.naturescope.dto.species.SpeciesResponseDto;
import com.naturescope.entity.enums.SpeciesCategory;
import com.naturescope.service.WildlifeService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/wildlife")
@CrossOrigin(origins = "*")
public class WildlifeController {

    private final WildlifeService wildlifeService;

    public WildlifeController(WildlifeService wildlifeService) {
        this.wildlifeService = wildlifeService;
    }

    @PostMapping("/species")
    public SpeciesResponseDto addSpecies(
            @Valid
            @RequestBody
            SpeciesRequestDto dto) {

        return wildlifeService.saveSpecies(dto);
    }

    @GetMapping("/species")
    public List<SpeciesResponseDto> getAllSpecies() {
        return wildlifeService.getAllSpecies();
    }

    @GetMapping("/species/{id}")
    public SpeciesResponseDto getSpeciesById(@PathVariable Long id) {

        return wildlifeService.getSpeciesById(id);
    }
    @GetMapping("/species/category/{category}")
    public List<SpeciesResponseDto> getSpeciesByCategory(@PathVariable SpeciesCategory category) {

        return wildlifeService.getSpeciesByCategory(category);
    }
    @GetMapping("/habitat")
    public List<SpeciesResponseDto> searchByHabitat(@RequestParam String habitat) {

        return wildlifeService.searchByHabitat(habitat);
    }
    @GetMapping("/search")
    public List<SpeciesResponseDto> searchByName(@RequestParam String name) {

        return wildlifeService.searchByName(name);
    }
    @GetMapping("/search/scientific")
    public List<SpeciesResponseDto> searchByScientific(@RequestParam String name) {
        return wildlifeService.searchScientificName(name);
    }
}