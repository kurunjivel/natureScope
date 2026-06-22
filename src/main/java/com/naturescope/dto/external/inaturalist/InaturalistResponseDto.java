package com.naturescope.dto.external.inaturalist;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class InaturalistResponseDto {

    @JsonProperty("total_results")
    private Integer totalResults;

    private Integer page;

    @JsonProperty("per_page")
    private Integer perPage;

    private List<ObservationDto> results;
}