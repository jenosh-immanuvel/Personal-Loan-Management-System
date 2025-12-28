package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import com.examly.springapp.model.Loan;
import com.examly.springapp.repository.LoanRepo;
import com.examly.springapp.service.LoanService;

@RestController
@RequestMapping("/api/loans")
public class LoanController {
    @Autowired
    private LoanRepo loanRepo;

    @Autowired
    private LoanService loanService;

    @PostMapping
    public ResponseEntity<Loan> addLoan(@RequestBody Loan loan)
    {
        return new ResponseEntity<>(loanRepo.save(loan),HttpStatus.CREATED);
    }

    @GetMapping("/{loanId}")
    public Loan getLoanById(@PathVariable Long loanId)
    {
        return loanRepo.findById(loanId).orElseThrow();
    }

    @GetMapping
    public ResponseEntity<List<Loan>>getAllLoans()
    {
        List<Loan>loan=loanRepo.findAll();
       // return ResponseEntity.ok(loan);
       return new ResponseEntity<>(loan,HttpStatus.OK);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<?> getLoansByStatus(@PathVariable String status)
    {
        List<Loan>loans=loanService.getLoansByStatus(status);
        if(loans==null || loans.isEmpty())
        {
            return new ResponseEntity<>("No loans found with status: "+status,HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(loans,HttpStatus.OK);
    }

    @PutMapping("/{loanId}")
    public Loan updateLoan(@PathVariable Long loanId,@RequestBody Loan updatedLoan)
    {
        Loan loan=loanRepo.findById(loanId).orElseThrow();
        loan.setInterestRate(updatedLoan.getInterestRate());
        loan.setTenureMonths(updatedLoan.getTenureMonths());

        loan.setStatus(updatedLoan.getStatus());
        return loanRepo.save(loan);
    }
    
}