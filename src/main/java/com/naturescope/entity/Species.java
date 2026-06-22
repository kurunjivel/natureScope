package com.naturescope.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.naturescope.entity.enums.SpeciesCategory;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;

@Entity
@Table(name = "species")
public class Species {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String commonName;

    @NotBlank
    @Column(nullable = false,unique =true)
    private String scientificName;

    @NotNull
    @Enumerated(EnumType.STRING)
    private SpeciesCategory category;

    private String conservationStatus;

    private String habitat;

    @Column(length = 1000)
    private String description;

    private String imageUrl;

    public Species() {
    }

    public Species(Long id,
                   String commonName,
                   String scientificName,
                   SpeciesCategory category,
                   String conservationStatus,
                   String habitat,
                   String description,
                   String imageUrl) {
        this.id = id;
        this.commonName = commonName;
        this.scientificName = scientificName;
        this.category = category;
        this.conservationStatus = conservationStatus;
        this.habitat = habitat;
        this.description = description;
        this.imageUrl = imageUrl;
    }
    @JsonIgnore
    @OneToMany(
            mappedBy = "species",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY
    )
    private List<Sighting> sightings;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCommonName() {
        return commonName;
    }

    public void setCommonName(String commonName) {
        this.commonName = commonName;
    }

    public String getScientificName() {
        return scientificName;
    }

    public void setScientificName(String scientificName) {
        this.scientificName = scientificName;
    }

    public SpeciesCategory getCategory() {
        return category;
    }

    public void setCategory(SpeciesCategory category) {
        this.category = category;
    }

    public String getConservationStatus() {
        return conservationStatus;
    }

    public void setConservationStatus(String conservationStatus) {
        this.conservationStatus = conservationStatus;
    }

    public String getHabitat() {
        return habitat;
    }

    public void setHabitat(String habitat) {
        this.habitat = habitat;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public List<Sighting> getSightings() {
        return sightings;
    }

    public void setSightings(List<Sighting> sightings) {
        this.sightings = sightings;
    }
}