package ej.spring.rev.mappers;

import org.springframework.stereotype.Component;

import ej.spring.rev.dtos.CustomerRequestDTO;
import ej.spring.rev.dtos.CustomerResponseDTO;
import ej.spring.rev.entities.Customer;

@Component
public class CustomerMapper {

    public Customer toEntity(CustomerRequestDTO dto) {
        Customer customer = new Customer();
        customer.setId(dto.getId());
        customer.setEmail(dto.getEmail());
        customer.setName(dto.getName());
        customer.setPassword(dto.getPassword());
        return customer;
    }

    public CustomerResponseDTO toResponseDTO(Customer customer) {
        CustomerResponseDTO dto = new CustomerResponseDTO();
        dto.setId(customer.getId());
        dto.setEmail(customer.getEmail());
        dto.setName(customer.getName());
        return dto;
    }
}
