package com.example.greenforce_pumps_api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.util.Objects;


@Entity
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;
    private String modelNumber;
    private String performanceDataUrl; // URL to the PDF performance data


    // Constructors
    public Product() {
        // Default constructor for JPA
    }


    // Constructor with all fields (excluding ID for creation)
    public Product(String name, String description, String modelNumber, String performanceDataUrl) {
        this.name = name;
        this.description = description;
        this.modelNumber = modelNumber;
        this.performanceDataUrl = performanceDataUrl;
    }

    // Constructor with ID (for updates)
    public Product(Long id, String name, String description, String modelNumber, String performanceDataUrl) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.modelNumber = modelNumber;
        this.performanceDataUrl = performanceDataUrl;
    }


    // Getters and Setters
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getModelNumber() {
        return modelNumber;
    }

    public void setModelNumber(String modelNumber) {
        this.modelNumber = modelNumber;
    }

    public String getPerformanceDataUrl() {
        return performanceDataUrl;
    }

    public void setPerformanceDataUrl(String performanceDataUrl) {
        this.performanceDataUrl = performanceDataUrl;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Product)) return false;
        Product product = (Product) o;
        return Objects.equals(id, product.id) &&
                Objects.equals(name, product.name) &&
                Objects.equals(description, product.description) &&
                Objects.equals(modelNumber, product.modelNumber) &&
                Objects.equals(performanceDataUrl, product.performanceDataUrl);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, description, modelNumber, performanceDataUrl);
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", modelNumber='" + modelNumber + '\'' +
                ", performanceDataUrl='" + performanceDataUrl + '\'' +
                '}';
    }
}
// This class represents a Product entity in the Greenforce Pumps API.
// It includes fields for the product's ID, name, description, model number, and a URL to its performance data PDF.