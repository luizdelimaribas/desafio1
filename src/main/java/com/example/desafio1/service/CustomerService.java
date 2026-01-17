package com.example.desafio1.service;







import java.util.ArrayList;
import java.util.List;
import java.util.Optional;



import org.springframework.stereotype.Service;

import com.example.desafio1.DTO.CustomerDetailsDTO;
import com.example.desafio1.DTO.DTOCustomer;
import com.example.desafio1.DTO.LoanDTO;
import com.example.desafio1.Entity.Customer;

import com.example.desafio1.Repository.CustomerRepository;


@Service
public class CustomerService {
    private final CustomerRepository repository;
   


    public CustomerService(CustomerRepository repository) {
        this.repository = repository;
       
    }



    public Customer cadastrarCustomer(DTOCustomer dto){
        Customer customer = new Customer();
        customer.setNome(dto.nome());
        customer.setAge(dto.age());
        customer.setCpf(dto.cpf());
        customer.setIncome(dto.income());
        customer.setLocation(dto.location());
        return repository.saveAndFlush(customer);
    
    }
        

    public CustomerDetailsDTO CustomerById(Long id){
        Optional <Customer> customerOptional = repository.findById(id);
 
         if (customerOptional.isPresent()) {
            Customer customer = customerOptional.get();
            List<LoanDTO> loans = new ArrayList<>();

             boolean qualifiesForGuaranteedAndPersonal = 
                (customer.getAge() < 30 && customer.getLocation().equals("SP")) || 
                (customer.getIncome() > 3000 && customer.getIncome() < 5000)   || 
                (customer.getIncome() < 3000);

            if (qualifiesForGuaranteedAndPersonal) {
                loans.add(new LoanDTO("GUARANTEED", 3));
                loans.add(new LoanDTO("PERSONAL", 4));
            }

            if (customer.getIncome() > 5000){
                loans.add(new LoanDTO("CONSIGNMENT", 2));
            } 

            return new CustomerDetailsDTO(customer.getNome(), loans);

         }

         else{
            throw new RuntimeException("Cliente nao encontrado");
         }



    }

    
     
    }


   