package com.naturescope.service;

import com.naturescope.dto.DashboardDto;
import com.naturescope.repository.SightingRepository;
import com.naturescope.repository.SpeciesRepository;
import org.springframework.stereotype.Service;

@Service
public class DashBoardService{
    private final SpeciesRepository speciesRepository;
    private final SightingRepository sightingRepository;

    public DashBoardService(SpeciesRepository speciesRepository, SightingRepository sightingRepository) {
        this.speciesRepository = speciesRepository;
        this.sightingRepository = sightingRepository;
    }

    public DashboardDto getInfo() {

        DashboardDto dto = new DashboardDto();

        dto.setTotalSpecies(
                speciesRepository.count());

        dto.setTotalSightings(
                sightingRepository.count());

        return dto;
    }

}
