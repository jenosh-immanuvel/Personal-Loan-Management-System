package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class LoanType {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long loanTypeId;
    private String typeName;
    private String description;
    private double interestRate;

    public LoanType()
    {}
    

    public LoanType(String typeName, String description, double interestRate) {
        this.typeName = typeName;
        this.description = description;
        this.interestRate = interestRate;
    }


    public void setLoanTypeId(long loanTypeId)
    {
        this.loanTypeId=loanTypeId;
    }
    public long getLoanTypeId()
    {
        return this.loanTypeId;
    }
    public void setTypeName(String typeName)
    {
        this.typeName=typeName;
    }
    public String getTypeName()
    {
        return this.typeName;
    }
    public void setDescription(String description)
    {
        this.description= description;
    }
    public String getDescription()
    {
        return this.description;
    }
    public void setInterestRate(double interestRate)
    {
        this.interestRate=interestRate;
    }
    public double getInterestRate()
    {
        return interestRate;
    }
}