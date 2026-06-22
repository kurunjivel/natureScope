package com.naturescope.service;

import com.naturescope.dto.aquatic.AquaticSpeciesRequestDto;
import com.naturescope.dto.aquatic.AquaticSpeciesResponseDto;
import com.naturescope.entity.AquaticSpecies;
import com.naturescope.entity.WaterBody;
import com.naturescope.entity.enums.AquaticSpeciesType;
import com.naturescope.exception.ResourceNotFoundException;
import com.naturescope.mapper.AquaticSpeciesMapper;
import com.naturescope.repository.AquaticSpeciesRepository;
import com.naturescope.repository.WaterBodyRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AquaticSpeciesService {

    private final AquaticSpeciesRepository repository;
    private final WaterBodyRepository waterBodyRepository;

    public AquaticSpeciesService(
            AquaticSpeciesRepository repository,
            WaterBodyRepository waterBodyRepository) {

        this.repository = repository;
        this.waterBodyRepository = waterBodyRepository;
    }

    public AquaticSpeciesResponseDto createSpecies(
            Long waterBodyId,
            AquaticSpeciesRequestDto dto) {

        WaterBody waterBody =
                waterBodyRepository.findById(waterBodyId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Water body not found"));

        AquaticSpecies species =
                AquaticSpeciesMapper.toEntity(dto);

        species.setWaterBody(waterBody);

        AquaticSpecies saved =
                repository.save(species);

        return AquaticSpeciesMapper.toDto(saved);
    }

    public List<AquaticSpeciesResponseDto> getAllSpecies() {

        return repository.findAll()
                .stream()
                .map(AquaticSpeciesMapper::toDto)
                .toList();
    }

    public AquaticSpeciesResponseDto getSpeciesById(
            Long id) {

        AquaticSpecies species =
                repository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Aquatic species not found"));

        return AquaticSpeciesMapper.toDto(species);
    }

    public List<AquaticSpeciesResponseDto> getByType(
            AquaticSpeciesType type) {

        return repository.findByType(type)
                .stream()
                .map(AquaticSpeciesMapper::toDto)
                .toList();
    }
}