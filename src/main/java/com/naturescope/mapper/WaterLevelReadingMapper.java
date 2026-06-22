package com.naturescope.mapper;

import com.naturescope.dto.waterlevelreading.WaterLevelReadingRequestDto;
import com.naturescope.dto.waterlevelreading.WaterLevelReadingResponseDto;
import com.naturescope.entity.WaterLevelReading;

public class WaterLevelReadingMapper {

    private WaterLevelReadingMapper() {
    }

    public static WaterLevelReading toEntity(
            WaterLevelReadingRequestDto dto) {

        WaterLevelReading reading =
                new WaterLevelReading();

        reading.setWaterLevel(dto.getWaterLevel());
        reading.setFlowRate(dto.getFlowRate());
        reading.setTemperature(dto.getTemperature());
        reading.setQualityIndex(dto.getQualityIndex());
        reading.setRecordedAt(dto.getRecordedAt());
        reading.setSource(dto.getSource());

        return reading;
    }

    public static WaterLevelReadingResponseDto toDto(
            WaterLevelReading reading) {

        WaterLevelReadingResponseDto dto =
                new WaterLevelReadingResponseDto();

        dto.setId(reading.getId());
        dto.setWaterLevel(reading.getWaterLevel());
        dto.setFlowRate(reading.getFlowRate());
        dto.setTemperature(reading.getTemperature());
        dto.setQualityIndex(reading.getQualityIndex());
        dto.setRecordedAt(reading.getRecordedAt());
        dto.setSource(reading.getSource());

        if (reading.getWaterBody() != null) {
            dto.setWaterBodyId(
                    reading.getWaterBody().getId());
        }

        return dto;
    }
}