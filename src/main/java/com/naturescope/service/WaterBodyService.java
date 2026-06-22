package com.naturescope.service;

import com.naturescope.dto.waterbody.WaterBodyRequestDto;
import com.naturescope.dto.waterbody.WaterBodyResponseDto;
import com.naturescope.entity.WaterBody;
import com.naturescope.entity.enums.WaterBodyType;
import com.naturescope.exception.ResourceNotFoundException;
import com.naturescope.mapper.WaterBodyMapper;
import com.naturescope.repository.WaterBodyRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WaterBodyService {

    private final WaterBodyRepository repository;

    public WaterBodyService(WaterBodyRepository repository) {
        this.repository = repository;
    }

    public WaterBodyResponseDto save(
            com.naturescope.dto.waterbody.@Valid WaterBodyRequestDto dto) {

        WaterBody waterBody =
                WaterBodyMapper.toEntity(dto);

        WaterBody saved =
                repository.save(waterBody);

        return WaterBodyMapper.toDto(saved);
    }

    public List<WaterBodyResponseDto> getAll() {

        return repository.findAll()
                .stream()
                .map(WaterBodyMapper::toDto)
                .toList();
    }

    public WaterBodyResponseDto getById(Long id) {

        WaterBody waterBody =
                repository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Water body not found"));

        return WaterBodyMapper.toDto(waterBody);
    }

    public List<WaterBodyResponseDto> getByType(
            WaterBodyType type) {

        return repository.findByType(type)
                .stream()
                .map(WaterBodyMapper::toDto)
                .toList();
    }

    public List<WaterBodyResponseDto> searchByCountry(
            String country) {

        return repository
                .findByCountryContainingIgnoreCase(country)
                .stream()
                .map(WaterBodyMapper::toDto)
                .toList();
    }

    public List<WaterBodyResponseDto> searchByName(
            String name) {

        return repository
                .findByNameContainingIgnoreCase(name)
                .stream()
                .map(WaterBodyMapper::toDto)
                .toList();
    }
}