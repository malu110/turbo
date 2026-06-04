package br.unitins.tp1.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public class EstoqueDTO {

    @NotNull
    @PositiveOrZero
    public Integer quantidadeAtual;

    @NotNull
    @PositiveOrZero
    public Integer quantidadeMinima;

    @NotBlank
    public String localizacao;
}