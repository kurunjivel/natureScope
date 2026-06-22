package com.naturescope.mapper;

import com.naturescope.dto.species.SpeciesRequestDto;
import com.naturescope.dto.species.SpeciesResponseDto;
import com.naturescope.entity.Species;

public class SpeciesMapper {

    private SpeciesMapper() {
    }

    public static Species toEntity(
            SpeciesRequestDto dto) {

        Species species = new Species();

        species.setCommonName(dto.getCommonName());
        species.setScientificName(dto.getScientificName());
        species.setCategory(dto.getCategory());
        species.setConservationStatus(
                dto.getConservationStatus());
        species.setHabitat(dto.getHabitat());
        species.setDescription(dto.getDescription());
        species.setImageUrl(dto.getImageUrl());

        return species;
    }

    public static SpeciesResponseDto toDto(
            Species species) {

        SpeciesResponseDto dto =
                new SpeciesResponseDto();

        dto.setId(species.getId());
        dto.setCommonName(species.getCommonName());
        dto.setScientificName(species.getScientificName());
        dto.setCategory(species.getCategory());
        dto.setConservationStatus(
                species.getConservationStatus());
        dto.setHabitat(species.getHabitat());
        dto.setDescription(species.getDescription());
        dto.setImageUrl(species.getImageUrl());

        return dto;
    }
}