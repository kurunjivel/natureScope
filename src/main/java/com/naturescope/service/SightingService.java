package com.naturescope.service;

import com.naturescope.dto.sighting.SightingRequestDto;
import com.naturescope.dto.sighting.SightingResponseDto;
import com.naturescope.entity.Sighting;
import com.naturescope.entity.Species;
import com.naturescope.exception.ResourceNotFoundException;
import com.naturescope.mapper.SightingMapper;
import com.naturescope.mapper.SpeciesMapper;
import com.naturescope.repository.SightingRepository;
import com.naturescope.repository.SpeciesRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SightingService {

    private final SightingRepository sightingRepository;
    private final SpeciesRepository speciesRepository;

    public SightingService(
            SightingRepository sightingRepository,
            SpeciesRepository speciesRepository) {

        this.sightingRepository = sightingRepository;
        this.speciesRepository = speciesRepository;
    }

    public SightingResponseDto addSighting(Long speciesId,
                                           SightingRequestDto sighting) {

        Species species = speciesRepository.findById(speciesId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Species not found"));

        Sighting sg = SightingMapper.toEntity(sighting);
        sg.setSpecies(species);
        Sighting savedSighting = sightingRepository.save(sg);


        return SightingMapper.toDto(savedSighting);
    }

    public Page<SightingResponseDto> getAllSightings(
            int page,
            int size) {

        Pageable pageable =
                PageRequest.of(page, size);

        return sightingRepository
                .findAll(pageable)
                .map(SightingMapper::toDto);
    }

    public SightingResponseDto getSighting(Long sightingId) {

        Sighting sighting =
                sightingRepository.findById(sightingId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Sighting not found with id "
                                                + sightingId));

        return SightingMapper.toDto(sighting);
    }
    public List<SightingResponseDto> getSightingsBySpecies(Long speciesId) {

        return sightingRepository
                .findBySpeciesId(speciesId)
                .stream()
                .map(SightingMapper::toDto)
                .toList();
    }

    public List<SightingResponseDto> getSightingsBySource(String source) {

        return sightingRepository
                .findBySourceIgnoreCase(source)
                .stream()
                .map(SightingMapper::toDto)
                .toList();
    }

    public List<SightingResponseDto> getSightingsByDateRange(LocalDate start, LocalDate end) {
        return sightingRepository.findByObservedAtBetween(
                start.atStartOfDay(),
                end.atTime(23,59,59)).stream()
                .map(SightingMapper::toDto)
                .collect(Collectors.toList());
    }
}