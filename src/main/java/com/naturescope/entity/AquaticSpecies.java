package com.naturescope.entity;

import com.naturescope.entity.enums.AquaticSpeciesType;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "aquatic_species")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class AquaticSpecies {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String commonName;

    @NotBlank
    @Column(nullable = false)
    private String scientificName;

    @NotNull
    @Enumerated(EnumType.STRING)
    private AquaticSpeciesType type;

    private String conservationStatus;

    private String habitat;

    @Column(length = 1000)
    private String description;

    private String imageUrl;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "water_body_id", nullable = false)
    private WaterBody waterBody;

}