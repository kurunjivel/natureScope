package com.naturescope.dto.external.inaturalist;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class TaxonDto {

    private String name;
    private String preferred_common_name;
    private DefaultPhotoDto default_photo;
    @JsonProperty("iconic_taxon_name")
    private String iconicTaxonName;
}