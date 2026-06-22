package com.naturescope.repository;

import com.naturescope.entity.WaterBody;
import com.naturescope.entity.enums.WaterBodyType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WaterBodyRepository
        extends JpaRepository<WaterBody, Long> {

    List<WaterBody> findByType(WaterBodyType type);

    List<WaterBody> findByCountryContainingIgnoreCase(String country);

    List<WaterBody> findByNameContainingIgnoreCase(String name);
}