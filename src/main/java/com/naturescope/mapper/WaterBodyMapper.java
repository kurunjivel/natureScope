package com.naturescope.mapper;

import com.naturescope.dto.waterbody.WaterBodyRequestDto;
import com.naturescope.dto.waterbody.WaterBodyResponseDto;
import com.naturescope.entity.WaterBody;

public class WaterBodyMapper {

    private WaterBodyMapper() {
    }

    public static WaterBody toEntity(
            WaterBodyRequestDto dto) {

        WaterBody waterBody = new WaterBody();

        waterBody.setName(dto.getName());
        waterBody.setType(dto.getType());
        waterBody.setCountry(dto.getCountry());
        waterBody.setAreaSqKm(dto.getAreaSqKm());
        waterBody.setLatitude(dto.getLatitude());
        waterBody.setLongitude(dto.getLongitude());
        waterBody.setUsgsSiteCode(dto.getUsgsSiteCode());
        waterBody.setDescription(dto.getDescription());

        return waterBody;
    }

    public static WaterBodyResponseDto toDto(
            WaterBody waterBody) {

        WaterBodyResponseDto dto =
                new WaterBodyResponseDto();

        dto.setId(waterBody.getId());
        dto.setName(waterBody.getName());
        dto.setType(waterBody.getType());
        dto.setCountry(waterBody.getCountry());
        dto.setAreaSqKm(waterBody.getAreaSqKm());
        dto.setLatitude(waterBody.getLatitude());
        dto.setLongitude(waterBody.getLongitude());
        dto.setUsgsSiteCode(waterBody.getUsgsSiteCode());
        dto.setDescription(waterBody.getDescription());

        return dto;
    }
}