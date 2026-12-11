package com.example.myapplication;

import java.io.Serializable;

public class Restaurant implements Serializable {
    private String id;
    private String name;
    private String type;
    private String description;
    private String location;
    private String logoUrl;
    private double rating;
    private String phone;

    public Restaurant() {
    }

    public Restaurant(String id, String name, String type, String description, String location, String logoUrl) {
        this(id, name, type, description, location, logoUrl, 4.5, "04-655-0000");
    }

    public Restaurant(String id, String name, String type, String description, String location, String logoUrl, double rating, String phone) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.description = description;
        this.location = location;
        this.logoUrl = logoUrl;
        this.rating = rating;
        this.phone = phone;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getLogoUrl() {
        return logoUrl;
    }

    public void setLogoUrl(String logoUrl) {
        this.logoUrl = logoUrl;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
