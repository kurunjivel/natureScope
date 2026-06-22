package com.naturescope.mapper;

import com.naturescope.dto.deforestationalert.DeforestationAlertRequestDto;
import com.naturescope.dto.deforestationalert.DeforestationAlertResponseDto;
import com.naturescope.entity.DeforestationAlert;

public class DeforestationAlertMapper {

    private DeforestationAlertMapper() {
    }

    public static DeforestationAlert toEntity(
            DeforestationAlertRequestDto dto) {

        DeforestationAlert alert =
                new DeforestationAlert();

        alert.setLatitude(dto.getLatitude());
        alert.setLongitude(dto.getLongitude());
        alert.setAffectedArea(dto.getAffectedArea());
        alert.setSource(dto.getSource());
        alert.setDetectedAt(dto.getDetectedAt());
        alert.setSeverity(dto.getSeverity());
        alert.setDescription(dto.getDescription());

        return alert;
    }

    public static DeforestationAlertResponseDto toDto(
            DeforestationAlert alert) {

        DeforestationAlertResponseDto dto =
                new DeforestationAlertResponseDto();

        dto.setId(alert.getId());
        dto.setLatitude(alert.getLatitude());
        dto.setLongitude(alert.getLongitude());
        dto.setAffectedArea(alert.getAffectedArea());
        dto.setSource(alert.getSource());
        dto.setDetectedAt(alert.getDetectedAt());
        dto.setSeverity(alert.getSeverity());
        dto.setDescription(alert.getDescription());

        if (alert.getForest() != null) {
            dto.setForestId(
                    alert.getForest().getId());
        }

        return dto;
    }
}