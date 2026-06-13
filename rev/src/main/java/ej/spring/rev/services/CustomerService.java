package ej.spring.rev.services;

import java.util.List;

import org.springframework.stereotype.Service;

import ej.spring.rev.dtos.CustomerRequestDTO;
import ej.spring.rev.dtos.CustomerResponseDTO;
import ej.spring.rev.entities.Customer;
import ej.spring.rev.exceptions.CustomerNotFoundException;
import ej.spring.rev.mappers.CustomerMapper;
import ej.spring.rev.repositories.CustomerRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;


@Transactional
@Service
@AllArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;
    

@Transactional
 public CustomerResponseDTO createCustomer(CustomerRequestDTO customerRequestDTO) throws CustomerNotFoundException {

    Customer customer = customerMapper.toEntity(customerRequestDTO);
    Customer savedCustomer = customerRepository.save(customer);
    return customerMapper.toResponseDTO(savedCustomer);
 }  
   
 public List<CustomerResponseDTO> getAllCustomers(){
    List<Customer> customers = customerRepository.findAll();
    return customers.stream().map(customerMapper :: toResponseDTO).toList();
 }

 @Transactional
 public void deleteCustomer(Long id){
    customerRepository.deleteById(id);
 }


 public CustomerResponseDTO updateCustomer(Long id, CustomerRequestDTO customerRequestDTO) throws CustomerNotFoundException {
    Customer existingCustomer = customerRepository.findById(id).orElseThrow(() -> new CustomerNotFoundException("Customer not found"));
    existingCustomer.setEmail(customerRequestDTO.getEmail());
    existingCustomer.setName(customerRequestDTO.getName());
    existingCustomer.setPassword(customerRequestDTO.getPassword());
    Customer updatedCustomer = customerRepository.save(existingCustomer);
    return customerMapper.toResponseDTO(updatedCustomer);
 }
}
