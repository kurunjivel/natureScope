package com.naturescope.dto.external.inaturalist;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class ObservationDto {

    private Long id;
    @JsonProperty("observed_on")
    private String observedOn;
    @JsonProperty("geojson")
    private GeoJsonDto geojson;
    private TaxonDto taxon;
}