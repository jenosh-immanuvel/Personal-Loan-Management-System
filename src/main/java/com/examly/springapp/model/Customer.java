package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Customer {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long customerId;
    
    private String customerName;
    private String email;
    private String phoneNumber;
    private String address;
    private Double creditScore;

    public Customer()
    {}
    
   
    public Customer(String customerName, String email, String phoneNumber, String address,double creditScore) {
        this.customerName = customerName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.creditScore=creditScore;
    }


    public void setCustomerId(Long customerId)
    {
        this.customerId=customerId;
    }
    public Long getCustomerId()
    {
        return customerId;
    }
    public void setCustomerName(String customerName)
    {
        this.customerName=customerName;
    }
    public String getCustomerName()
    {
        return customerName;
    }
    public void setEmail(String email)
    {
        this.email=email;
    }
    public String getEmail()
    {
        return email;
    }
    public void setPhoneNumber(String phoneNumber)
    {
        this.phoneNumber=phoneNumber;
    }
    public String getPhoneNumber()
    {
        return phoneNumber;
    }
    public void setAddress(String address)
    {
        this.address=address;
    }
    public String getAddress()
    {
        return address;
    }


    public Double getCreditScore() {
        return creditScore;
    }


    public void setCreditScore(Double creditScore) {
        this.creditScore = creditScore;
    }
    


    
}