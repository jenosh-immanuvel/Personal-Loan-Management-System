
package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.LoanType;
import com.examly.springapp.repository.LoanTypeRepo;

@Service
public class LoanTypeService {

    @Autowired
    private LoanTypeRepo loanTypeRepo;

    public LoanType addLoanType(LoanType loanType) {
        return loanTypeRepo.save(loanType);
    }

    public List<LoanType> getAllLoanTypes() {
        return loanTypeRepo.findAll();
    }

    public LoanType updateLoanType(Long loanTypeId, LoanType loanType) {
        LoanType existingLoanType = loanTypeRepo.findById(loanTypeId)
                .orElseThrow();

        existingLoanType.setTypeName(loanType.getTypeName());
        existingLoanType.setDescription(loanType.getDescription());
        existingLoanType.setInterestRate(loanType.getInterestRate());

        return loanTypeRepo.save(existingLoanType);
    }
}