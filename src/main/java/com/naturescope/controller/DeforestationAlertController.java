package com.naturescope.controller;

import com.naturescope.dto.deforestationalert.DeforestationAlertRequestDto;
import com.naturescope.dto.deforestationalert.DeforestationAlertResponseDto;
import com.naturescope.entity.DeforestationAlert;
import com.naturescope.service.DeforestationAlertService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/forest-alerts")
public class DeforestationAlertController {

    private final DeforestationAlertService service;

    public DeforestationAlertController(
            DeforestationAlertService service) {

        this.service = service;
    }

    @PostMapping("/{forestId}")
    public DeforestationAlertResponseDto createAlert(
           @Valid @PathVariable Long forestId,
            @Valid @RequestBody DeforestationAlertRequestDto alert) {

        return service.createAlert(forestId, alert);
    }

    @GetMapping
    public List<DeforestationAlertResponseDto> getAllAlerts() {
        return service.getAllAlerts();
    }
}