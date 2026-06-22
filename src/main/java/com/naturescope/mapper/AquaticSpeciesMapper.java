package com.naturescope.mapper;

import com.naturescope.dto.aquatic.AquaticSpeciesRequestDto;
import com.naturescope.dto.aquatic.AquaticSpeciesResponseDto;
import com.naturescope.entity.AquaticSpecies;

public class AquaticSpeciesMapper {

    private AquaticSpeciesMapper() {
    }

    public static AquaticSpecies toEntity(
            AquaticSpeciesRequestDto dto) {

        AquaticSpecies species =
                new AquaticSpecies();

        species.setCommonName(dto.getCommonName());
        species.setScientificName(dto.getScientificName());
        species.setType(dto.getType());
        species.setConservationStatus(
                dto.getConservationStatus());
        species.setHabitat(dto.getHabitat());
        species.setDescription(dto.getDescription());
        species.setImageUrl(dto.getImageUrl());

        return species;
    }

    public static AquaticSpeciesResponseDto toDto(
            AquaticSpecies species) {

        AquaticSpeciesResponseDto dto =
                new AquaticSpeciesResponseDto();

        dto.setId(species.getId());
        dto.setCommonName(species.getCommonName());
        dto.setScientificName(species.getScientificName());
        dto.setType(species.getType());
        dto.setConservationStatus(
                species.getConservationStatus());
        dto.setHabitat(species.getHabitat());
        dto.setDescription(species.getDescription());
        dto.setImageUrl(species.getImageUrl());

        if (species.getWaterBody() != null) {
            dto.setWaterBodyId(
                    species.getWaterBody().getId());
        }

        return dto;
    }
}