package com.transit.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

/**
 * Route entity — persisted via JPA, validated via Jakarta Bean Validation.
 * Keeps the same field contract as Part 1's Route.java (destination + distance)
 * but adds an auto-generated id required for REST operations.
 */
@Entity
@Table(name = "routes")
public class Route {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Destination must not be blank")
    @Size(min = 2, max = 100, message = "Destination must be between 2 and 100 characters")
    @Column(nullable = false)
    private String destination;

    @NotNull(message = "Distance is required")
    @Min(value = 1, message = "Distance must be at least 1 km")
    @Max(value = 10000, message = "Distance cannot exceed 10,000 km")
    @Column(nullable = false)
    private Integer distance;

    // ── Constructors ──────────────────────────────────────────────────────────

    public Route() {}

    public Route(String destination, Integer distance) {
        this.destination = destination;
        this.distance    = distance;
    }

    // ── Getters & Setters ─────────────────────────────────────────────────────

    public Long getId()                        { return id; }
    public void setId(Long id)                 { this.id = id; }

    public String getDestination()                   { return destination; }
    public void   setDestination(String destination) { this.destination = destination; }

    public Integer getDistance()                  { return distance; }
    public void    setDistance(Integer distance)  { this.distance = distance; }
}
