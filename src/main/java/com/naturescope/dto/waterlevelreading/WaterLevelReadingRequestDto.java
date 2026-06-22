package com.naturescope.dto.waterlevelreading;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class WaterLevelReadingRequestDto {

    @NotNull
    private Double waterLevel;

    @NotNull
    private Double flowRate;

    private Double temperature;

    private Double qualityIndex;

    @NotNull
    private LocalDateTime recordedAt;

    @NotNull
    private String source;
}