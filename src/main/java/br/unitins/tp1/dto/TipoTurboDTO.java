package br.unitins.tp1.dto;

import jakarta.validation.constraints.NotBlank;

public class TipoTurboDTO {

    @NotBlank
    public String nome;

    @NotBlank
    public String descricao;
}