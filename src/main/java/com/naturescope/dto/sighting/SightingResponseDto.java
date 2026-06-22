package com.naturescope.dto.sighting;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class SightingResponseDto {

    private Long id;

    private Double latitude;

    private Double longitude;

    private LocalDateTime observedAt;

    private String observerName;

    private String source;

    private Long speciesId;

    private String speciesName;
}