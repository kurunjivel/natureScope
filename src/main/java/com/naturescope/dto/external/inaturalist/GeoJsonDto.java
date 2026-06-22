package com.naturescope.dto.external.inaturalist;

import lombok.Data;

import java.util.List;

@Data
public class GeoJsonDto {
    private String type;
    private List<Double> coordinates;
}
