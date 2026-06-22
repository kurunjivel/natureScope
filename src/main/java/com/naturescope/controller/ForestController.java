package com.naturescope.controller;

import com.naturescope.dto.forest.ForestRequestDto;
import com.naturescope.dto.forest.ForestResponseDto;
import com.naturescope.entity.enums.ThreatLevel;
import com.naturescope.service.ForestService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/forests")
@CrossOrigin(origins = "*")
public class ForestController {

    private final ForestService forestService;

    public ForestController(ForestService forestService) {
        this.forestService = forestService;
    }

    @PostMapping
    public ForestResponseDto createForest(
            @Valid
            @RequestBody
            ForestRequestDto dto) {

        return forestService.saveForest(dto);
    }

    @GetMapping
    public List<ForestResponseDto> getAllForests() {
        return forestService.getAllForests();
    }

    @GetMapping("/{id}")
    public ForestResponseDto getForestById(
            @PathVariable Long id) {

        return forestService.getForestById(id);
    }

    @GetMapping("/threat/{level}")
    public List<ForestResponseDto> getByThreatLevel(
            @PathVariable ThreatLevel level) {

        return forestService.getByThreatLevel(level);
    }

    @GetMapping("/country")
    public List<ForestResponseDto> searchByCountry(
            @RequestParam String country) {

        return forestService.searchByCountry(country);
    }

    @GetMapping("/search")
    public List<ForestResponseDto> searchByName(
            @RequestParam String name) {

        return forestService.searchByName(name);
    }
}