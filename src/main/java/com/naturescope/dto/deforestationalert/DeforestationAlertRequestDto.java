package com.naturescope.dto.deforestationalert;

import com.naturescope.entity.enums.AlertSeverity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class DeforestationAlertRequestDto {

    private Double latitude;

    private Double longitude;

    private Double affectedArea;

    @NotBlank
    private String source;

    @NotNull
    private LocalDateTime detectedAt;

    @NotNull
    private AlertSeverity severity;

    private String description;
}