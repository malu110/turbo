package br.unitins.tp1.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CategoriaDTO {

    @NotBlank
    public String nome;

    public String descricao;

    @NotNull
    public Boolean ativo;
}