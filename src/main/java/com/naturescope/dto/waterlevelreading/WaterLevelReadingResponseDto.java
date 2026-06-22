package com.naturescope.dto.waterlevelreading;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class WaterLevelReadingResponseDto {

    private Long id;

    private Double waterLevel;

    private Double flowRate;

    private Double temperature;

    private Double qualityIndex;

    private LocalDateTime recordedAt;

    private String source;

    private Long waterBodyId;
}