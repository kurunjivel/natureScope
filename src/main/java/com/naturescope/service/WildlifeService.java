package com.naturescope.service;

import com.naturescope.dto.species.SpeciesRequestDto;
import com.naturescope.dto.species.SpeciesResponseDto;
import com.naturescope.entity.Species;
import com.naturescope.entity.enums.SpeciesCategory;
import com.naturescope.exception.ResourceNotFoundException;
import com.naturescope.mapper.SpeciesMapper;
import com.naturescope.repository.SpeciesRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WildlifeService {

    private final SpeciesRepository speciesRepository;

    public WildlifeService(SpeciesRepository speciesRepository) {
        this.speciesRepository = speciesRepository;
    }

    public SpeciesResponseDto saveSpecies(
            @Valid SpeciesRequestDto dto) {

        Species species =
                SpeciesMapper.toEntity(dto);

        Species saved =
                speciesRepository.save(species);

        return SpeciesMapper.toDto(saved);
    }

    public List<SpeciesResponseDto> getAllSpecies() {

        return speciesRepository.findAll()
                .stream()
                .map(SpeciesMapper::toDto)
                .toList();
    }

    public SpeciesResponseDto getSpeciesById(Long id) {

        Species species =
                speciesRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Species not found with id " + id));

        return SpeciesMapper.toDto(species);
    }

    public List<SpeciesResponseDto> getSpeciesByCategory(
            SpeciesCategory category) {

        return speciesRepository.findByCategory(category)
                .stream()
                .map(SpeciesMapper::toDto)
                .toList();
    }

    public List<SpeciesResponseDto> searchByHabitat(
            String habitat) {

        return speciesRepository
                .findByHabitatContainingIgnoreCase(habitat)
                .stream()
                .map(SpeciesMapper::toDto)
                .toList();
    }

    public List<SpeciesResponseDto> searchByName(
            String name) {

        return speciesRepository
                .findByCommonNameContainingIgnoreCase(name)
                .stream()
                .map(SpeciesMapper::toDto)
                .toList();
    }

    public List<SpeciesResponseDto> searchScientificName(
            String scientificName) {

        return speciesRepository
                .findByScientificNameContainingIgnoreCase(
                        scientificName)
                .stream()
                .map(SpeciesMapper::toDto)
                .toList();
    }
}