package com.naturescope.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "water_level_readings")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class WaterLevelReading {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    private Double waterLevel;

    private Double flowRate;

    private Double temperature;

    private Double qualityIndex;

    @NotNull
    private LocalDateTime recordedAt;

    @NotBlank
    private String source;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "water_body_id", nullable = false)
    private WaterBody waterBody;
}