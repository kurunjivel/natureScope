package com.naturescope.dto.aquatic;

import com.naturescope.entity.enums.AquaticSpeciesType;
import lombok.Data;

@Data
public class AquaticSpeciesResponseDto {

    private Long id;

    private String commonName;

    private String scientificName;

    private AquaticSpeciesType type;

    private String conservationStatus;

    private String habitat;

    private String description;

    private String imageUrl;

    private Long waterBodyId;
}