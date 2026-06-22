package com.naturescope.repository;

import com.naturescope.entity.Species;
import com.naturescope.entity.enums.SpeciesCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SpeciesRepository extends JpaRepository<Species, Long> {
    List<Species> findByCategory(SpeciesCategory category);
    List<Species> findByHabitatContainingIgnoreCase(String habitat);
    List<Species> findByCommonNameContainingIgnoreCase(String commonName);
    Optional<Species> findByScientificName(String scientificName);

    List<Species> findByScientificNameContainingIgnoreCase(String scientificName);
}

