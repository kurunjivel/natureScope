package com.naturescope.dto.species;

import com.naturescope.entity.enums.SpeciesCategory;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class SpeciesRequestDto {

    @NotBlank
    private String commonName;

    @NotBlank
    private String scientificName;

    @NotNull
    private SpeciesCategory category;

    private String conservationStatus;

    private String habitat;

    private String description;

    private String imageUrl;
}