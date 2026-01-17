package com.example.desafio1.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.desafio1.DTO.CustomerDetailsDTO;
import com.example.desafio1.DTO.DTOCustomer;

import com.example.desafio1.Entity.Customer;

import com.example.desafio1.service.CustomerService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;






@RestController
@RequestMapping("/custumers")
public class CustomerController {

    private CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }

    @PostMapping
    Customer create(@RequestBody DTOCustomer dto) {
        return service.cadastrarCustomer(dto);
    }

    

    @GetMapping ("/{id}")
     public ResponseEntity<CustomerDetailsDTO> resposta(@PathVariable Long id){
        try {
            CustomerDetailsDTO dados = service.CustomerById(id);
            return ResponseEntity.ok(dados);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
        
    }

 
    
    
    

}
