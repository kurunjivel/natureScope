package com.naturescope.repository;

import com.naturescope.entity.AquaticSpecies;
import com.naturescope.entity.enums.AquaticSpeciesType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface AquaticSpeciesRepository
        extends JpaRepository<AquaticSpecies, Long> {

    List<AquaticSpecies> findByType(
            AquaticSpeciesType type);

    List<AquaticSpecies>
    findByCommonNameContainingIgnoreCase(
            String commonName);

    List<AquaticSpecies>
    findByConservationStatusContainingIgnoreCase(
            String status);
}