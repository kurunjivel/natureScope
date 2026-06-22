package com.naturescope.repository;

import com.naturescope.entity.Forest;
import com.naturescope.entity.enums.ThreatLevel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface ForestRepository
        extends JpaRepository<Forest, Long> {

    List<Forest> findByThreatLevel(ThreatLevel threatLevel);

    List<Forest> findByCountryContainingIgnoreCase(String country);

    List<Forest> findByNameContainingIgnoreCase(String name);
}