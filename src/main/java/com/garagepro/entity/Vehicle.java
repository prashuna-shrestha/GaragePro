package com.garagepro.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "vehicles")
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String vehicleType;
    private String plateNumber;
    private String brand;
    private String model;
    private String year;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    // ===== ID =====

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    // ===== VEHICLE TYPE =====

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    // ===== PLATE NUMBER =====

    public String getPlateNumber() {
        return plateNumber;
    }

    public void setPlateNumber(String plateNumber) {
        this.plateNumber = plateNumber;
    }

    // ===== BRAND =====

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    // ===== MODEL =====

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    // ===== YEAR =====

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
    }

    // ===== CUSTOMER =====

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
}