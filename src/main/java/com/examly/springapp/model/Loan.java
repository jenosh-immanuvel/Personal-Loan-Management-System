package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Loan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long loanId;
    private double loanAmount;
    private double interestRate;
    private int tenureMonths;
    private String status;

    @ManyToOne
    private Customer customer;

    @ManyToOne
    private LoanType loanType;

    public Loan()
    {}

    

    public Loan(double loanAmount, double interestRate, int tenureMonths, String status, Customer customer, LoanType loanType) {
        this.loanAmount = loanAmount;
        this.interestRate = interestRate;
        this.tenureMonths = tenureMonths;
        this.status = status;
        this.customer=customer;
        this.loanType=loanType;
    }



    public void setLoanId(long loanId)
    {
        this.loanId=loanId;
    }
    public long getLoanId()
    {
        return loanId;
    }
    public void setLoanAmount(double loanAmount)
    {
        this.loanAmount=loanAmount;
    }
    public double getLoanAmount()
    {
        return loanAmount;
    }
    public void setInterestRate(double interestRate)
    {
        this.interestRate=interestRate;
    }
    public double getInterestRate()
    {
        return interestRate;
    }
    public void setTenureMonths(int tenureMonths)
    {
        this.tenureMonths=tenureMonths;
    }
    public int getTenureMonths()
    {
        return tenureMonths;
    }
    public void setStatus(String status)
    {
        this.status=status;
    }
    public String getStatus()
    {
        return status;
    }

    public void setCustomer(Customer customer)
    {
        this.customer=customer;
    }
    public void setLoanType(LoanType loanType)
    {
        this.loanType=loanType;
    }
    public Customer getCustomer()
    {
        return customer;
    }
    public LoanType getLoanType()
    {
        return loanType;
    }
    
}