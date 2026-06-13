package ej.spring.rev.dtos;

import lombok.Data;

@Data
public class CustomerResponseDTO {

    private Long id; 
    private String email;
    private String name;
}
