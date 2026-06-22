package com.naturescope.entity;

import com.naturescope.entity.enums.AlertSeverity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "deforestation_alerts")
@Getter
@Setter
@NoArgsConstructor
public class DeforestationAlert {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double latitude;

    private Double longitude;

    private Double affectedArea;

    @NotBlank
    private String source;

    @NotNull
    private LocalDateTime detectedAt;

    @NotNull
    @Enumerated(EnumType.STRING)
    private AlertSeverity severity;

    @Column(length = 1000)
    private String description;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "forest_id", nullable = false)
    private Forest forest;

}