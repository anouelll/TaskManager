package ej.spring.rev.auth.dto;



public record LoginRequestDTO(
    String email,
    String password
) {}
