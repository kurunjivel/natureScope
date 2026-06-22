package com.naturescope.dto.forest;

import com.naturescope.entity.enums.ThreatLevel;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ForestRequestDto {

    @NotBlank
    private String name;

    @NotBlank
    private String country;

    private String region;

    private Double areaSqKm;

    @NotNull
    private ThreatLevel threatLevel;

    private String description;

    private String gfwId;
}