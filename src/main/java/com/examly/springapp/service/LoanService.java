package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Loan;
import com.examly.springapp.repository.LoanRepo;

@Service

public class LoanService {
    @Autowired
    private LoanRepo loanRepo;
    public List <Loan> getLoansByStatus(String status)
    {
        return loanRepo.findLoansByStatus(status);
    }
    
    // public List<Loan> getLoansById(Loan loanId)
    // {
    //     return loanRepo.findByStatus(status);
    // }
}