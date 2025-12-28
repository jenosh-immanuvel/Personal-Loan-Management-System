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

import com.examly.springapp.model.LoanType;
import com.examly.springapp.service.LoanTypeService;

// import java.util.List;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.HttpStatus;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.PathVariable;
// import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.PutMapping;
// import org.springframework.web.bind.annotation.RequestBody;
// import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.RestController;

// import com.examly.springapp.model.LoanType;
// import com.examly.springapp.repository.LoanTypeRepo;

// @RestController
// @RequestMapping("/api/loantypes")


// public class LoanTypeController {
//     @Autowired
//     private LoanTypeRepo loanTypeRepo;

//     @PostMapping
//     public ResponseEntity<LoanType> addLoanType(@RequestBody LoanType loanType)
//     {
//         return new ResponseEntity<>(loanTypeRepo.save(loanType),HttpStatus.CREATED);
//     }

//     @GetMapping
//     public List<LoanType>getAllLoanType()
//     {
//         return loanTypeRepo.findAll();
//     }

//     @PutMapping("/{LoanTypeId}")
//     public LoanType updateLoanType(@PathVariable Long LoanTypeId ,@RequestBody LoanType updatedLoanType)
//     {
//         LoanType loantype=loanTypeRepo.findById(LoanTypeId).orElseThrow();

//         loantype.setTypeName(updatedLoanType.getTypeName());

//         loantype.setDescription(updatedLoanType.getDescription());
//         loantype.setInterestRate(updatedLoanType.getInterestRate());
//         return loanTypeRepo.save(loantype);
//     }
    
    
// }

@RestController
@RequestMapping("/api/loantypes")
public class LoanTypeController {

    @Autowired
    private LoanTypeService loanTypeService;

    @PostMapping
    public ResponseEntity<LoanType> addLoanType(@RequestBody LoanType loanType) {
        return new ResponseEntity<>(
                loanTypeService.addLoanType(loanType),
                HttpStatus.CREATED
        );
    }

    @GetMapping
    public List<LoanType> getAllLoanType() {
        return loanTypeService.getAllLoanTypes();
    }

    @PutMapping("/{loanTypeId}")
    public LoanType updateLoanType(
            @PathVariable Long loanTypeId,
            @RequestBody LoanType loanType) {
        return loanTypeService.updateLoanType(loanTypeId, loanType);
    }
}