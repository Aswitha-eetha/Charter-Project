package com.infy.assignment.repository;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.infy.assignment.entity.Customer;


@Repository
public interface CustomerRepository extends JpaRepository<Customer,Integer> {

   List<Customer> findAll();

   Optional<Customer> findById(int id);

  void delete(int id);

}