package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Customer;
import com.examly.springapp.repository.CustomerRepo;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepo customerRepo;

    public List<Customer> getCustomerByEmail(String email)
    {
        return customerRepo.findByEmail(email);
    }

    public List <Customer> getCustomersByCreditScore(double score)
    {
        return customerRepo.findCustomersByCreditScore(score);
    }

    public Page<Customer> getCustomerWithPagination(int page,int size)
    {
        Pageable pageable=PageRequest.of(page, size,Sort.by("customerId").ascending());
        return customerRepo.findAll(pageable);
    }

}