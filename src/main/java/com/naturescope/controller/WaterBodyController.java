package com.naturescope.controller;

import com.naturescope.dto.waterbody.WaterBodyRequestDto;
import com.naturescope.dto.waterbody.WaterBodyResponseDto;
import com.naturescope.entity.enums.WaterBodyType;
import com.naturescope.service.WaterBodyService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/water-bodies")
@CrossOrigin(origins = "*")
public class WaterBodyController {

    private final WaterBodyService service;

    public WaterBodyController(WaterBodyService service) {
        this.service = service;
    }

    @PostMapping
    public WaterBodyResponseDto create(
            @Valid
            @RequestBody
            WaterBodyRequestDto dto) {

        return service.save(dto);
    }

    @GetMapping
    public List<WaterBodyResponseDto> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public WaterBodyResponseDto getById(
            @PathVariable Long id) {

        return service.getById(id);
    }

    @GetMapping("/type/{type}")
    public List<WaterBodyResponseDto> getByType(
            @PathVariable WaterBodyType type) {

        return service.getByType(type);
    }

    @GetMapping("/country")
    public List<WaterBodyResponseDto> getByCountry(
            @RequestParam String country) {

        return service.searchByCountry(country);
    }

    @GetMapping("/search")
    public List<WaterBodyResponseDto> search(
            @RequestParam String name) {

        return service.searchByName(name);
    }
}