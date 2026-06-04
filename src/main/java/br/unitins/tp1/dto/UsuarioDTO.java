package br.unitins.tp1.dto;

import br.unitins.tp1.model.Perfil;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class UsuarioDTO {

    @NotBlank
    public String login;

    @NotBlank
    public String senha;

    @NotNull
    public Perfil perfil;
}