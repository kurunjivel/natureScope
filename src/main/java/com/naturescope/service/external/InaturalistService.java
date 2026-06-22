package com.naturescope.service.external;

import com.naturescope.dto.external.inaturalist.InaturalistResponseDto;
import com.naturescope.dto.external.inaturalist.ObservationDto;
import com.naturescope.entity.Species;
import com.naturescope.entity.enums.SpeciesCategory;
import com.naturescope.repository.SightingRepository;
import com.naturescope.repository.SpeciesRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.naturescope.entity.Sighting;
import java.time.LocalDate;
@Service
public class InaturalistService {
    private final RestTemplate restTemplate;
    private final SpeciesRepository speciesRepository;
    private final SightingRepository sightingRepository;
    public InaturalistService(
            RestTemplate restTemplate,
            SpeciesRepository speciesRepository,
            SightingRepository sightingRepository) {
        this.restTemplate = restTemplate;
        this.speciesRepository = speciesRepository;
        this.sightingRepository = sightingRepository;
    }
    public InaturalistResponseDto getObservations() {
        String url =
                "https://api.inaturalist.org/v1/observations?per_page=20";
        return restTemplate.getForObject(
                url,
                InaturalistResponseDto.class);
    }
    public String getRawResponse() {
        String url =
                "https://api.inaturalist.org/v1/observations?page=10";
        return restTemplate.getForObject(
                url,
                String.class);
    }
    public String importObservations() {
        InaturalistResponseDto response = getObservations();
        int importedSpecies = 0;
        int importedSightings = 0;

        for (ObservationDto obs : response.getResults()) {
            if (obs.getTaxon() == null) {
                continue;
            }
            Species species = new Species();
            species.setScientificName(
                    obs.getTaxon().getName());

            String commonName =
                    obs.getTaxon().getPreferred_common_name();

            if (commonName == null || commonName.isBlank()) {
                commonName = obs.getTaxon().getName();
            }

            species.setCommonName(commonName);
            species.setCategory(
                    mapCategory(
                            obs.getTaxon().getIconicTaxonName()
                    )
            );

            if (obs.getTaxon().getDefault_photo() != null) {
                species.setImageUrl(
                        obs.getTaxon()
                                .getDefault_photo()
                                .getMedium_url());
            }
            Species speciesToUse =
                    speciesRepository
                            .findByScientificName(
                                    obs.getTaxon().getName())
                            .orElse(null);

            if (speciesToUse == null) {

                speciesToUse =
                        speciesRepository.save(species);

                importedSpecies++;
            }
            Sighting sighting = new Sighting();

            sighting.setSpecies(speciesToUse);

            sighting.setSource("iNaturalist");

            sighting.setObserverName("iNaturalist User");

            if (obs.getObservedOn() != null) {

                LocalDate date =
                        LocalDate.parse(
                                obs.getObservedOn());

                sighting.setObservedAt(
                        date.atStartOfDay());
            }else{
                continue;
            }
            if (obs.getGeojson() != null &&
                    obs.getGeojson().getCoordinates() != null &&
                    obs.getGeojson().getCoordinates().size() >= 2) {

                sighting.setLongitude(
                        obs.getGeojson()
                                .getCoordinates()
                                .get(0));

                sighting.setLatitude(
                        obs.getGeojson()
                                .getCoordinates()
                                .get(1));
            }
            sightingRepository.save(sighting);
            importedSightings++;
        }
        return importedSpecies + " species, " + importedSightings + " sightings imported";
    }
    private SpeciesCategory mapCategory(String iconicTaxonName) {
        if (iconicTaxonName == null) {
            return SpeciesCategory.OTHER;
        }
        return switch (iconicTaxonName.toLowerCase()) {
            case "mammalia" -> SpeciesCategory.MAMMAL;
            case "aves" -> SpeciesCategory.BIRD;
            case "reptilia" -> SpeciesCategory.REPTILE;
            case "amphibia" -> SpeciesCategory.AMPHIBIAN;
            case "actinopterygii" -> SpeciesCategory.FISH;
            case "insecta" -> SpeciesCategory.INSECT;
            case "plantae" -> SpeciesCategory.PLANT;
            case "fungi" -> SpeciesCategory.FUNGI;
            default -> SpeciesCategory.OTHER;
        };
    }
}