package com.infy.assignment.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.infy.assignment.dto.CustomerDTO;
import com.infy.assignment.service.CustomerService;

import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerController {

   @Autowired
   private CustomerService customerService;

   @GetMapping
   public ResponseEntity<List<CustomerDTO>> getAllCustomers() {
     List<CustomerDTO> customers=customerService.getAllCustomers();
       return ResponseEntity.ok(customers);
   }

   @GetMapping("/{id}")
   public ResponseEntity<CustomerDTO> getCustomerById(@PathVariable int id) {
       CustomerDTO customer = customerService.getCustomerById(id);
       if (customer != null) {
           return ResponseEntity.ok(customer);
       } else {
           return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
       }
   }

   @PostMapping
   public ResponseEntity<String> addCustomer(@RequestBody CustomerDTO dto) {
       customerService.addCustomer(dto);
       return ResponseEntity.status(HttpStatus.CREATED).body("Customer added successfully");
   }

   @PutMapping
   public ResponseEntity<String> updateCustomer(@RequestBody CustomerDTO dto) {
       customerService.updateCustomer(dto);
       return ResponseEntity.ok("Customer updated successfully");
   }

   @DeleteMapping("/{id}")
   public ResponseEntity<String> deleteCustomer(@PathVariable int id) {
       customerService.deleteCustomer(id);
       return ResponseEntity.ok("Customer deleted successfully");
   }
}

