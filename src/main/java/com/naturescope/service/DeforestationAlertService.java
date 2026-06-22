package com.naturescope.service;

import com.naturescope.dto.deforestationalert.DeforestationAlertRequestDto;
import com.naturescope.dto.deforestationalert.DeforestationAlertResponseDto;
import com.naturescope.entity.DeforestationAlert;
import com.naturescope.entity.Forest;
import com.naturescope.exception.ResourceNotFoundException;
import com.naturescope.mapper.DeforestationAlertMapper;
import com.naturescope.repository.DeforestationAlertRepository;
import com.naturescope.repository.ForestRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DeforestationAlertService {

    private final DeforestationAlertRepository alertRepository;
    private final ForestRepository forestRepository;

    public DeforestationAlertService(
            DeforestationAlertRepository alertRepository,
            ForestRepository forestRepository) {

        this.alertRepository = alertRepository;
        this.forestRepository = forestRepository;
    }

    public DeforestationAlertResponseDto createAlert(
            Long forestId,
            DeforestationAlertRequestDto alert) {

        Forest forest = forestRepository.findById(forestId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Forest not found"));

        DeforestationAlert df = DeforestationAlertMapper.toEntity(alert);
        df.setForest(forest);
        DeforestationAlert saved = alertRepository.save(df);
        return DeforestationAlertMapper.toDto(saved);
    }

    public List<DeforestationAlertResponseDto> getAllAlerts() {
        return  alertRepository.findAll().stream().map(DeforestationAlertMapper::toDto).collect(Collectors.toList());
    }
}