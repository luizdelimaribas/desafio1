package com.example.desafio1.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.desafio1.Entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long>{

}
