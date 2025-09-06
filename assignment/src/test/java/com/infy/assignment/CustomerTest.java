package com.infy.assignment;

import com.infy.assignment.dto.CustomerDTO;
import com.infy.assignment.entity.Customer;
import com.infy.assignment.repository.CustomerRepository;
import com.infy.assignment.service.CustomerServiceImpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.modelmapper.ModelMapper;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class CustomerTest {

   private CustomerRepository customerRepository;
   private ModelMapper modelMapper;
   private CustomerServiceImpl customerService;

   @BeforeEach
   public void setUp() {
       customerRepository = mock(CustomerRepository.class);
       modelMapper = new ModelMapper();
       customerService = new CustomerServiceImpl();
       customerService.customerRepository = customerRepository;
       customerService.modelMapper = modelMapper;
   }

   @Test
   public void testGetAllCustomers() {
       Customer c1 = new Customer(1, "Alice", "alice@example.com");
       Customer c2 = new Customer(2, "Bob", "bob@example.com");

       when(customerRepository.findAll()).thenReturn(Arrays.asList(c1, c2));

       List<CustomerDTO> result = customerService.getAllCustomers();

       assertEquals(2, result.size());
       assertEquals("Alice", result.get(0).getName());
       assertEquals("Bob", result.get(1).getName());
   }

   @Test
   public void testGetCustomerById_Found() {
       Customer customer = new Customer(1, "Alice", "alice@example.com");
       when(customerRepository.findById(1)).thenReturn(Optional.of(customer));

       CustomerDTO result = customerService.getCustomerById(1);

       assertNotNull(result);
       assertEquals("Alice", result.getName());
       assertEquals("alice@example.com", result.getEmail());
   }

   @Test
   public void testGetCustomerById_NotFound() {
       when(customerRepository.findById(99)).thenReturn(Optional.empty());

       RuntimeException exception = assertThrows(RuntimeException.class, () -> {
           customerService.getCustomerById(99);
       });

       assertEquals("Customer not found with ID: 99", exception.getMessage());
   }

   @Test
   public void testAddCustomer() {
       CustomerDTO dto = new CustomerDTO(1, "Alice", "alice@example.com");

       customerService.addCustomer(dto);

       verify(customerRepository, times(1)).save(any(Customer.class));
   }

   @Test
   public void testUpdateCustomer() {
       CustomerDTO dto = new CustomerDTO(1, "Alice", "alice@example.com");

       customerService.updateCustomer(dto);

       verify(customerRepository, times(1)).save(any(Customer.class));
   }

   @Test
   void testDeleteCustomer_CallsRepositoryDelete() {
       int customerId = 1;

       customerService.deleteCustomer(customerId);

       //verify interaction with repository
       verify(customerRepository, times(1)).delete(customerId);
   }

}