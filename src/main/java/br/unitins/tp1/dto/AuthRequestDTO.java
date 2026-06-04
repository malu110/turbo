package br.unitins.tp1.dto;

import jakarta.validation.constraints.NotBlank;

public record AuthRequestDTO(
    @NotBlank String login,
    @NotBlank String senha
) {}