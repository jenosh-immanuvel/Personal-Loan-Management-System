package com.examly.springapp.model;

import java.sql.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Payment {
    @Id
    private long paymentId;
    private double amount;
    private Date paymentDate;

    @ManyToOne
    private Loan loan;
    
    public Payment()
    {}
    

    public Payment(double amount, Date paymentDate, Loan loan) {
        this.amount = amount;
        this.paymentDate = paymentDate;
        this.loan=loan;
    }


    public void setPaymentId(long paymentId){
        this.paymentId=paymentId;
    }
    public long getPaymentId()
    {
        return paymentId;
    }
    public void setAmount(double amount)
    {
        this.amount=amount;
    }
    public double getAmount()
    {
        return amount;
    }
    public void setPaymentDate(Date paymentDate)
    {
        this.paymentDate=paymentDate;
    }
    public Date getPaymentDate()
    {
        return paymentDate;
    }
     public void setLoan(Loan loan)
     {
         this.loan=loan;
     }
     public Loan getLoan()
     {
         return loan;
     }
    
}