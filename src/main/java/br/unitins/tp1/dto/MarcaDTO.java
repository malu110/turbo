package br.unitins.tp1.dto;

import jakarta.validation.constraints.NotBlank;

public class MarcaDTO {

    @NotBlank
    public String nome;

    @NotBlank
    public String paisOrigem;
}