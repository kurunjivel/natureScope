package com.naturescope.dto.forest;

import com.naturescope.entity.enums.ThreatLevel;
import lombok.Data;

@Data
public class ForestResponseDto {

    private Long id;

    private String name;

    private String country;

    private String region;

    private Double areaSqKm;

    private ThreatLevel threatLevel;

    private String description;

    private String gfwId;
}