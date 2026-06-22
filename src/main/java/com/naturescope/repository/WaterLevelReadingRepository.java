package com.naturescope.repository;

import com.naturescope.entity.WaterLevelReading;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WaterLevelReadingRepository extends JpaRepository<WaterLevelReading,Long> {
}
