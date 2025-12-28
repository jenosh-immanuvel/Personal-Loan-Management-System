package com.examly.springapp.controller;

import java.util.List;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Customer;
import com.examly.springapp.repository.CustomerRepo;
import com.examly.springapp.service.CustomerService;

@RestController
@RequestMapping("/api/customers")

public class CustomerController {

  @Autowired
  private CustomerRepo customerRepo;
  
  @Autowired
  private CustomerService customerservice;

  @PostMapping
   public ResponseEntity<Customer> createCustomer(@RequestBody(required=false) Customer customer){
    if(customer==null){
      return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
    }
    return new ResponseEntity<>(customerRepo.save(customer),HttpStatus.CREATED);
   }
   @GetMapping("/{customerId}")
    public Customer getCustomerById(@PathVariable Long customerId)
    {
        
        return customerRepo.findById(customerId).orElseThrow();
    }

    @GetMapping
    public ResponseEntity<List<Customer>> getAllCustomer()
    {
      List<Customer>customer=customerRepo.findAll();
      return ResponseEntity.ok(customer);
    }
   
    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<Page<Customer>> getCustomerWithPagination(@PathVariable int page,@PathVariable int size)
    {
     Page<Customer>customerPage=customerservice.getCustomerWithPagination(page,size);
     return new ResponseEntity<>(customerPage,HttpStatus.OK);
    } 

    @PutMapping("/{customerId}")
    public Customer updateCustomer(@PathVariable Long customerId,@RequestBody Customer updatedCustomer)
    {
        Customer customer=customerRepo.findById(customerId).orElseThrow();
        customer.setCustomerName(updatedCustomer.getCustomerName());
        customer.setEmail(updatedCustomer.getEmail());
        customer.setPhoneNumber(updatedCustomer.getPhoneNumber());
        customer.setAddress(updatedCustomer.getAddress());
        customer.setCreditScore(updatedCustomer.getCreditScore());

        return customerRepo.save(customer);
    }

    @DeleteMapping("/{customerId}")
     public String deleteCustomer(@PathVariable Long customerId)
     {
         customerRepo.deleteById(customerId);
         return "Deleted Successfully";
     }

     @GetMapping("/email/{email}")
     public ResponseEntity<?> getCustomerByEmail(@PathVariable String email)
     {
      List<Customer>customers=customerservice.getCustomerByEmail(email);
      if(customers==null || customers.isEmpty())
      {
        return new ResponseEntity<>("Customer not found with email: "+email,HttpStatus.NOT_FOUND);
      }
      return new ResponseEntity<>(customers,HttpStatus.OK);
     }

     @GetMapping("/creditScore/{score}")
     public ResponseEntity<?>getCustomersByCreditScore(@PathVariable double score)
     {
      List<Customer> customers=customerservice.getCustomersByCreditScore(score);
      if(customers==null || customers.isEmpty())
      {
        return new ResponseEntity<>("No customers found with credit score >= "+score,HttpStatus.NOT_FOUND);
      }
      return new ResponseEntity<>(customers,HttpStatus.OK);
     }

    
}