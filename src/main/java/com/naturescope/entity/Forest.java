package com.naturescope.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.naturescope.entity.enums.ThreatLevel;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;

@Entity
@Table(name = "forests")
public class Forest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String name;

    @NotBlank
    private String country;

    private String region;

    private Double areaSqKm;

    @NotNull
    @Enumerated(EnumType.STRING)
    private ThreatLevel threatLevel;

    @Column(length = 1000)
    private String description;

    private String gfwId;

    public Forest() {
    }

    public Forest(Long id,
                  String name,
                  String country,
                  String region,
                  Double areaSqKm,
                  ThreatLevel threatLevel,
                  String description,
                  String gfwId) {
        this.id = id;
        this.name = name;
        this.country = country;
        this.region = region;
        this.areaSqKm = areaSqKm;
        this.threatLevel = threatLevel;
        this.description = description;
        this.gfwId = gfwId;
    }
    @JsonIgnore
    @OneToMany(
            mappedBy = "forest",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY
    )
    private List<DeforestationAlert> alerts;
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public Double getAreaSqKm() {
        return areaSqKm;
    }

    public void setAreaSqKm(Double areaSqKm) {
        this.areaSqKm = areaSqKm;
    }

    public ThreatLevel getThreatLevel() {
        return threatLevel;
    }

    public void setThreatLevel(ThreatLevel threatLevel) {
        this.threatLevel = threatLevel;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getGfwId() {
        return gfwId;
    }

    public void setGfwId(String gfwId) {
        this.gfwId = gfwId;
    }

    public List<DeforestationAlert> getAlerts() {
        return alerts;
    }

    public void setAlerts(List<DeforestationAlert> alerts) {
        this.alerts = alerts;
    }
}