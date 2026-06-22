package com.naturescope.mapper;

import com.naturescope.dto.sighting.SightingRequestDto;
import com.naturescope.dto.sighting.SightingResponseDto;
import com.naturescope.entity.Sighting;

public class SightingMapper {

    private SightingMapper() {
    }

    public static Sighting toEntity(
            SightingRequestDto dto) {

        Sighting sighting =
                new Sighting();

        sighting.setLatitude(dto.getLatitude());
        sighting.setLongitude(dto.getLongitude());
        sighting.setObservedAt(dto.getObservedAt());
        sighting.setObserverName(dto.getObserverName());
        sighting.setSource(dto.getSource());

        return sighting;
    }

    public static SightingResponseDto toDto(
            Sighting sighting) {

        SightingResponseDto dto =
                new SightingResponseDto();

        dto.setId(sighting.getId());
        dto.setLatitude(sighting.getLatitude());
        dto.setLongitude(sighting.getLongitude());
        dto.setObservedAt(sighting.getObservedAt());
        dto.setObserverName(
                sighting.getObserverName());
        dto.setSource(sighting.getSource());

        if (sighting.getSpecies() != null) {
            dto.setSpeciesId(
                    sighting.getSpecies().getId());
        }

        return dto;
    }
}