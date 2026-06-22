package com.naturescope.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.naturescope.entity.enums.WaterBodyType;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "water_bodies")
@Getter
@Setter
@NoArgsConstructor
public class WaterBody {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String name;

    @NotNull
    @Enumerated(EnumType.STRING)
    private WaterBodyType type;

    @NotBlank
    private String country;

    private Double areaSqKm;

    private Double latitude;

    private Double longitude;

    private String usgsSiteCode;

    @Column(length = 1000)
    private String description;

    @JsonIgnore
    @OneToMany(
            mappedBy = "waterBody",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY
    )
    private List<WaterLevelReading> readings;

    @JsonIgnore
    @OneToMany(
            mappedBy = "waterBody",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY
    )
    private List<AquaticSpecies> aquaticSpecies;
}