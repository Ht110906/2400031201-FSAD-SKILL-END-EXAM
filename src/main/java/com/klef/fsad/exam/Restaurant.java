package com.klef.fsad.exam;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "restaurant")
public class Restaurant 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    @Temporal(TemporalType.DATE)
    private Date date;

    private String status;

    // Additional fields
    private String location;
    private String cuisineType;
    private double rating;
    private long contactNumber;

    public Restaurant() {}

    // Full constructor (IMPORTANT)
    public Restaurant(String name, Date date, String status,
                      String location, String cuisineType,
                      double rating, long contactNumber) 
    {
        this.name = name;
        this.date = date;
        this.status = status;
        this.location = location;
        this.cuisineType = cuisineType;
        this.rating = rating;
        this.contactNumber = contactNumber;
    }

    // Getters & Setters
    public int getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getCuisineType() { return cuisineType; }
    public void setCuisineType(String cuisineType) { this.cuisineType = cuisineType; }

    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }

    public long getContactNumber() { return contactNumber; }
    public void setContactNumber(long contactNumber) { this.contactNumber = contactNumber; }
}