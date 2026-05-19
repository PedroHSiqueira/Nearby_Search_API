package com.siqueira.dev.nearbysearchapi.model;

import com.siqueira.dev.nearbysearchapi.enums.Categories;
import jakarta.persistence.*;

import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "places")
public class Places {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String name;

    @Enumerated(EnumType.STRING)
    private Categories categories;

    private Float latitude;

    private Float Longitude;

    private OffsetDateTime workingTime;

    private Short rating;

    private Boolean active;
}
