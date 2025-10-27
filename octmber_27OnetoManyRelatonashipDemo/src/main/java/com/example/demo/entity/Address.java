package com.example.demo.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

/**
 * Address Entity
 *
 * This class represents the Address table in the database.
 * Each address belongs to a single employee (Many addresses → One employee).
 *
 * Author: Ashok Pawar
 * Date: 2025-10-27
 */
@Entity
public class Address {

    // Primary key (Auto-generated)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    // Address details
    private String flatNo;
    private String wingNo;
    private String societyName;
    private String laneNo;
    private String landMark;
    private String city;
    private int pinCode;
    private String state;
    private String country;

    /**
     * Relationship mapping:
     * Many addresses can belong to one employee.
     * The 'e_id' column in the Address table will store the Employee ID.
     */
    @ManyToOne
    @JoinColumn(name = "e_id", referencedColumnName = "id")
    @JsonBackReference
    private Employee employee;

    // ---------------- Getters and Setters ----------------

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getFlatNo() {
        return flatNo;
    }
    public void setFlatNo(String flatNo) {
        this.flatNo = flatNo;
    }

    public String getWingNo() {
        return wingNo;
    }
    public void setWingNo(String wingNo) {
        this.wingNo = wingNo;
    }

    public String getSocietyName() {
        return societyName;
    }
    public void setSocietyName(String societyName) {
        this.societyName = societyName;
    }

    public String getLaneNo() {
        return laneNo;
    }
    public void setLaneNo(String laneNo) {
        this.laneNo = laneNo;
    }

    public String getLandMark() {
        return landMark;
    }
    public void setLandMark(String landMark) {
        this.landMark = landMark;
    }

    public String getCity() {
        return city;
    }
    public void setCity(String city) {
        this.city = city;
    }

    public int getPinCode() {
        return pinCode;
    }
    public void setPinCode(int pinCode) {
        this.pinCode = pinCode;
    }

    public String getState() {
        return state;
    }
    public void setState(String state) {
        this.state = state;
    }

    public String getCountry() {
        return country;
    }
    public void setCountry(String country) {
        this.country = country;
    }

    public Employee getEmployee() {
        return employee;
    }
    public void setEmployee(Employee employee) {
        this.employee = employee;
    }
}
