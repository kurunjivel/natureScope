package com.naturescope.dto.sighting;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class SightingRequestDto {

    private Double latitude;

    private Double longitude;

    @NotNull
    private LocalDateTime observedAt;

    @NotBlank
    private String observerName;

    @NotBlank
    private String source;
}