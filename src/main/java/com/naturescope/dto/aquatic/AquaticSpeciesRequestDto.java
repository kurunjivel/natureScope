package com.naturescope.dto.aquatic;

import com.naturescope.entity.enums.AquaticSpeciesType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AquaticSpeciesRequestDto {

    @NotBlank
    private String commonName;

    @NotBlank
    private String scientificName;

    @NotNull
    private AquaticSpeciesType type;

    private String conservationStatus;

    private String habitat;

    private String description;

    private String imageUrl;
}