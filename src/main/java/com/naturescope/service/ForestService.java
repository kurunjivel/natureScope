package com.naturescope.service;

import com.naturescope.dto.forest.ForestRequestDto;
import com.naturescope.dto.forest.ForestResponseDto;
import com.naturescope.entity.Forest;
import com.naturescope.entity.enums.ThreatLevel;
import com.naturescope.exception.ResourceNotFoundException;
import com.naturescope.mapper.ForestMapper;
import com.naturescope.repository.ForestRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ForestService {

    private final ForestRepository forestRepository;

    public ForestService(ForestRepository forestRepository) {
        this.forestRepository = forestRepository;
    }

    public ForestResponseDto saveForest(
            ForestRequestDto dto) {

        Forest forest =
                ForestMapper.toEntity(dto);

        Forest saved =
                forestRepository.save(forest);

        return ForestMapper.toDto(saved);
    }

    public List<ForestResponseDto> getAllForests() {

        return forestRepository.findAll()
                .stream()
                .map(ForestMapper::toDto)
                .toList();
    }

    public ForestResponseDto getForestById(
            Long id) {

        Forest forest =
                forestRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Forest not found"));

        return ForestMapper.toDto(forest);
    }

    public List<ForestResponseDto> getByThreatLevel(
            ThreatLevel threatLevel) {

        return forestRepository
                .findByThreatLevel(threatLevel)
                .stream()
                .map(ForestMapper::toDto)
                .toList();
    }

    public List<ForestResponseDto> searchByCountry(
            String country) {

        return forestRepository
                .findByCountryContainingIgnoreCase(country)
                .stream()
                .map(ForestMapper::toDto)
                .toList();
    }

    public List<ForestResponseDto> searchByName(
            String name) {

        return forestRepository
                .findByNameContainingIgnoreCase(name)
                .stream()
                .map(ForestMapper::toDto)
                .toList();
    }
}