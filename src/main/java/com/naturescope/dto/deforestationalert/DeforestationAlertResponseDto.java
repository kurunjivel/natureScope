package com.naturescope.dto.deforestationalert;

import com.naturescope.entity.enums.AlertSeverity;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class DeforestationAlertResponseDto {

    private Long id;

    private Double latitude;

    private Double longitude;

    private Double affectedArea;

    private String source;

    private LocalDateTime detectedAt;

    private AlertSeverity severity;

    private String description;

    private Long forestId;
}