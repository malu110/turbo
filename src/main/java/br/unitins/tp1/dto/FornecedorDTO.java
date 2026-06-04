package br.unitins.tp1.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class FornecedorDTO {

    @NotBlank
    public String nome;

    @Email
    @NotBlank
    public String email;

    @NotBlank
    public String telefone;

    @NotBlank
    public String razaoSocial;

    @NotBlank
    public String cnpj;
}