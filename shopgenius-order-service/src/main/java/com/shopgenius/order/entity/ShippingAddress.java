package com.shopgenius.order.entity;

import jakarta.persistence.Embeddable;

@Embeddable
public class ShippingAddress {
    
    private String fullName;
    private String email;
    private String phone;
    private String address;
    private String city;
    private String zipCode;
    private String state;
    
    // Constructors
    public ShippingAddress() {}
    
    // Getters and Setters
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    
    public String getZipCode() { return zipCode; }
    public void setZipCode(String zipCode) { this.zipCode = zipCode; }
    
    public String getState() { return state; }
    public void setState(String state) { this.state = state; }
}