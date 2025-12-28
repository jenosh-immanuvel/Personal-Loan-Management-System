package com.examly.springapp.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.examly.springapp.model.Loan;

@Repository
public interface LoanRepo extends JpaRepository<Loan,Long>{

   @Query("SELECT l FROM Loan l WHERE l.status= :status")
   List<Loan> findLoansByStatus(@Param("status")String status);
}