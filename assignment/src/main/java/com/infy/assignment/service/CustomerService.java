package com.infy.assignment.service;

import java.util.List;
import com.infy.assignment.dto.CustomerDTO;

public interface CustomerService {

   List<CustomerDTO> getAllCustomers();
   CustomerDTO getCustomerById(int id);
   void addCustomer(CustomerDTO customerDTO);
   void updateCustomer(CustomerDTO customerDTO);
   void deleteCustomer(int id);

}