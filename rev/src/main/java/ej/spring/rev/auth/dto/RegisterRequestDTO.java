package ej.spring.rev.auth.dto;

import ej.spring.rev.enums.Roles;

public record RegisterRequestDTO(String name, String email, String password, Roles role) {

}
