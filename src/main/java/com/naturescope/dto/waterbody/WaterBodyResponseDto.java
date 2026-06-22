package com.naturescope.dto.waterbody;

import com.naturescope.entity.enums.WaterBodyType;
import lombok.Data;

@Data
public class WaterBodyResponseDto {

    private Long id;

    private String name;

    private WaterBodyType type;

    private String country;

    private Double areaSqKm;

    private Double latitude;

    private Double longitude;

    private String usgsSiteCode;

    private String description;
}