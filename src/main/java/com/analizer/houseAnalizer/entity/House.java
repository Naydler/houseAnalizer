package com.analizer.houseAnalizer.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class House {

    @Id
    private String propertyCode;

    private String thumbnail;
    private String externalReference;
    private Integer numPhotos;
    private String floor;
    private Double price;
    private String propertyType;
    private String operation;
    private Double size;
    private Boolean exterior;
    private Integer rooms;
    private Integer bathrooms;
    @Column(length = 500)
    private String address;
    private String province;
    private String municipality;
    private String district;
    private String country;
    private String neighborhood;
    private Double latitude;
    private Double longitude;
    private Boolean showAddress;

    @Column(length = 500)
    private String url;

    @Column(length = 10000)
    private String description;
    private Boolean hasVideo;
    private String status;
    private Boolean newDevelopment;
    private Boolean hasLift;
    private Double priceByArea;

    @Column(name = "source")
    private String fromField;
}
