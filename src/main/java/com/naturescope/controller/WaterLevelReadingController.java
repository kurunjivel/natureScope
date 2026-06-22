package com.naturescope.controller;

import com.naturescope.dto.waterlevelreading.WaterLevelReadingRequestDto;
import com.naturescope.dto.waterlevelreading.WaterLevelReadingResponseDto;
import com.naturescope.entity.WaterLevelReading;
import com.naturescope.service.WaterLevelReadingService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/water-readings")
public class WaterLevelReadingController {

    private final WaterLevelReadingService service;

    public WaterLevelReadingController(
            WaterLevelReadingService service) {

        this.service = service;
    }

    @PostMapping("/{waterBodyId}")
    public WaterLevelReadingResponseDto createReading(
            @Valid @PathVariable Long waterBodyId,
           @Valid  @RequestBody WaterLevelReadingRequestDto reading) {

        return service.createReading(
                waterBodyId,
                reading);
    }

    @GetMapping
    public List<WaterLevelReadingResponseDto> getAllReadings() {
        return service.getAllReadings();
    }

    @GetMapping("/{id}")
    public WaterLevelReadingResponseDto getReadingById(
            @PathVariable Long id) {

        return service.getReadingById(id);
    }
}