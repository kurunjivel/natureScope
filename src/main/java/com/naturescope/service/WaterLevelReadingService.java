package com.naturescope.service;

import com.naturescope.dto.waterlevelreading.WaterLevelReadingRequestDto;
import com.naturescope.dto.waterlevelreading.WaterLevelReadingResponseDto;
import com.naturescope.entity.WaterBody;
import com.naturescope.entity.WaterLevelReading;
import com.naturescope.exception.ResourceNotFoundException;
import com.naturescope.mapper.WaterBodyMapper;
import com.naturescope.mapper.WaterLevelReadingMapper;
import com.naturescope.repository.WaterBodyRepository;
import com.naturescope.repository.WaterLevelReadingRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class WaterLevelReadingService {

    private final WaterLevelReadingRepository readingRepository;
    private final WaterBodyRepository waterBodyRepository;

    public WaterLevelReadingService(
            WaterLevelReadingRepository readingRepository,
            WaterBodyRepository waterBodyRepository) {

        this.readingRepository = readingRepository;
        this.waterBodyRepository = waterBodyRepository;
    }

    public WaterLevelReadingResponseDto createReading(
            Long waterBodyId,
            @Valid WaterLevelReadingRequestDto reading) {

        WaterBody waterBody =
                waterBodyRepository.findById(waterBodyId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Water body not found"));

        WaterLevelReading rd = WaterLevelReadingMapper.toEntity(reading);


        rd.setWaterBody(waterBody);
        WaterLevelReading saved = readingRepository.save(rd);
        return WaterLevelReadingMapper.toDto(saved);
    }

    public List<WaterLevelReadingResponseDto> getAllReadings() {

        return readingRepository.findAll().stream().map(WaterLevelReadingMapper::toDto).collect(Collectors.toList());
    }

    public WaterLevelReadingResponseDto getReadingById(Long id) {
        WaterLevelReading reading = readingRepository.findById(id).orElseThrow(()->new ResourceNotFoundException ("WaterLeveling Reading not found"));
        return WaterLevelReadingMapper.toDto(reading);
    }
}