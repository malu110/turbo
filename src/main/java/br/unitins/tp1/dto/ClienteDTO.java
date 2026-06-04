package br.unitins.tp1.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class ClienteDTO {

    @NotBlank
    public String nome;

    @NotBlank
    public String cpf;

    @Email
    @NotBlank
    public String email;

    @NotBlank
    public String telefone;
}