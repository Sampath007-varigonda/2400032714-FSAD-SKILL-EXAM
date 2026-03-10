package com.klef.fsad.exam.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

@Entity
@Table(name = "restaurants")
public class Restaurant {

    @Id
    @Column(name = "restaurant_id", nullable = false)
    @NotNull(message = "Restaurant ID must not be null")
    private Long restaurantId;

    @Column(name = "name", nullable = false, length = 100)
    @NotNull(message = "Name must not be null")
    @Size(min = 1, max = 100)
    private String name;

    @Column(name = "opening_date")
    private LocalDate date;

    @Column(name = "status", length = 20)
    private String status;

    @Column(name = "location", length = 200)
    private String location;

    @Column(name = "cuisine_type", length = 50)
    private String cuisineType;

    public Restaurant() {
    }

    public Restaurant(Long restaurantId, String name, LocalDate date,
                      String status, String location, String cuisineType) {
        this.restaurantId = restaurantId;
        this.name = name;
        this.date = date;
        this.status = status;
        this.location = location;
        this.cuisineType = cuisineType;
    }

    public Long getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(Long restaurantId) {
        this.restaurantId = restaurantId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getCuisineType() {
        return cuisineType;
    }

    public void setCuisineType(String cuisineType) {
        this.cuisineType = cuisineType;
    }
}

