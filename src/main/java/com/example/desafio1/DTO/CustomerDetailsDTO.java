package com.example.desafio1.DTO;

import java.util.List;

public record CustomerDetailsDTO(String nome, List<LoanDTO> loans) {

}
