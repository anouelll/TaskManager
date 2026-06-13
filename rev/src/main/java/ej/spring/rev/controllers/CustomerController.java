package ej.spring.rev.controllers;

import java.util.List;

import org.springframework.security.core.parameters.P;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import ej.spring.rev.dtos.CustomerRequestDTO;
import ej.spring.rev.dtos.CustomerResponseDTO;
import ej.spring.rev.dtos.TaskDTO;
import ej.spring.rev.services.CustomerService;
import ej.spring.rev.services.TaskService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
public class CustomerController {

    private final TaskService taskService;
    private final CustomerService customerService;
    

    @GetMapping("/customers")
    public List<CustomerResponseDTO> getAllCustomers(){
        return customerService.getAllCustomers();
    }

    @PostMapping("/customers")
    public CustomerResponseDTO saveCustomer(@Valid @RequestBody CustomerRequestDTO customerResponseDTO){
        return customerService.createCustomer(customerResponseDTO);
    }

    @DeleteMapping("/customers/{id}")
    public void deleteCustomer(@P("id") Long id){
        customerService.deleteCustomer(id); }

    @PutMapping("/customers/{id}")
    public CustomerResponseDTO updateCustomer(@P("id") Long id, @Valid @RequestBody CustomerRequestDTO customerRequestDTO){
        return customerService.updateCustomer(id, customerRequestDTO);}
    
    @GetMapping("/customers/{customerId}/tasks")
    public List<TaskDTO> getTasksByCustomerId(@P("customerId") Long customerId, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size){
        return taskService.getTasksByCustomerId(customerId, page, size);}

    
}
