package com.naturescope.mapper;

import com.naturescope.dto.forest.ForestRequestDto;
import com.naturescope.dto.forest.ForestResponseDto;
import com.naturescope.entity.Forest;

public class ForestMapper {

    private ForestMapper() {
    }

    public static Forest toEntity(
            ForestRequestDto dto) {

        Forest forest = new Forest();

        forest.setName(dto.getName());
        forest.setCountry(dto.getCountry());
        forest.setRegion(dto.getRegion());
        forest.setAreaSqKm(dto.getAreaSqKm());
        forest.setThreatLevel(dto.getThreatLevel());
        forest.setDescription(dto.getDescription());
        forest.setGfwId(dto.getGfwId());

        return forest;
    }

    public static ForestResponseDto toDto(
            Forest forest) {

        ForestResponseDto dto =
                new ForestResponseDto();

        dto.setId(forest.getId());
        dto.setName(forest.getName());
        dto.setCountry(forest.getCountry());
        dto.setRegion(forest.getRegion());
        dto.setAreaSqKm(forest.getAreaSqKm());
        dto.setThreatLevel(forest.getThreatLevel());
        dto.setDescription(forest.getDescription());
        dto.setGfwId(forest.getGfwId());

        return dto;
    }
}