
package com.infy.assignment.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.infy.assignment.dto.CustomerDTO;
import com.infy.assignment.entity.Customer;
import com.infy.assignment.repository.CustomerRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class CustomerServiceImpl implements CustomerService {

   @Autowired
   public CustomerRepository customerRepository;
   
   public ModelMapper modelMapper=new ModelMapper();

   @Override
   public List<CustomerDTO> getAllCustomers() {
    return customerRepository.findAll().stream().map(c -> new CustomerDTO(c.getCustomerId(), c.getName(), c.getEmail()))
    		.collect(Collectors.toList());
     //using modelMapper
//        List<Customer> customers = customerRepository.findAll();
//        return modelMapper.map(customers, new TypeToken<List<CustomerDTO>>() {}.getType());
   }

   @Override
   public CustomerDTO getCustomerById(int id) {
        Optional<Customer> optionalCustomer = customerRepository.findById(id);
       
       if (optionalCustomer.isPresent()) {
           Customer customer = optionalCustomer.get();
           return new CustomerDTO(customer.getCustomerId(), customer.getName(), customer.getEmail());
       } else {
           throw new RuntimeException("Customer not found with ID: " + id);
       }
   }


   @Override
   public void addCustomer(CustomerDTO dto) {
      // customerRepository.save(new Customer(dto.getCustomerId(), dto.getName(), dto.getEmail()));
      
         //another way using model Mapper
       Customer customer = modelMapper.map(dto, Customer.class);
       customerRepository.save(customer);
   }

   @Override
   public void updateCustomer(CustomerDTO dto) {
      customerRepository.save(new Customer(dto.getCustomerId(), dto.getName(), dto.getEmail()));
   }

   @Override
   public void deleteCustomer(int id) {
       customerRepository.delete(id);
   }
}