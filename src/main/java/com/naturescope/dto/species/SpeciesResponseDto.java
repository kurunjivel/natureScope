package com.naturescope.dto.species;

import com.naturescope.entity.enums.SpeciesCategory;
import lombok.Data;

@Data
public class SpeciesResponseDto {

    private Long id;

    private String commonName;

    private String scientificName;

    private SpeciesCategory category;

    private String conservationStatus;

    private String habitat;

    private String description;

    private String imageUrl;
}