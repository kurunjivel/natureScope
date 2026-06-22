package com.naturescope.dto.waterbody;

import com.naturescope.entity.enums.WaterBodyType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class WaterBodyRequestDto {

    @NotBlank
    private String name;

    @NotNull
    private WaterBodyType type;

    @NotBlank
    private String country;

    private Double areaSqKm;

    private Double latitude;

    private Double longitude;

    private String usgsSiteCode;

    private String description;
}