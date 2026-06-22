package com.naturescope.repository;

import com.naturescope.entity.Sighting;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface SightingRepository
        extends JpaRepository<Sighting, Long> {
    List<Sighting> findBySpeciesId(Long speciesId);
    List<Sighting> findByObservedAtBetween(LocalDateTime start, LocalDateTime end);
    List<Sighting> findBySourceIgnoreCase(String scource);

}