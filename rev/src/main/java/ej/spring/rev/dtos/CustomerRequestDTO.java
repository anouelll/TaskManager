package ej.spring.rev.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CustomerRequestDTO {

    private Long id;
    @NotBlank
    @Email(message = "Email should be valid")
    private String email;
    @NotBlank
    @Size(min = 6, message = "Password should be at least 6 characters")
    private String password;
    private String name;

}
