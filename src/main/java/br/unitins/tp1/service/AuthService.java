package br.unitins.tp1.service;

import br.unitins.tp1.dto.AuthRequestDTO;
import br.unitins.tp1.dto.AuthResponseDTO;
import br.unitins.tp1.model.Usuario;
import br.unitins.tp1.repository.UsuarioRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;

@ApplicationScoped
public class AuthService {

    @Inject
    UsuarioRepository usuarioRepository;

    @Inject
    HashService hashService;

    @Inject
    JwtService jwtService;

    public AuthResponseDTO login(AuthRequestDTO dto) {
        Usuario usuario = usuarioRepository.findByLogin(dto.login())
                .orElseThrow(() -> new WebApplicationException(
                        "Login ou senha inválidos",
                        Response.Status.UNAUTHORIZED
                ));

        if (!hashService.verificarBcrypt(dto.senha(), usuario.senhaHash)) {
            throw new WebApplicationException(
                    "Login ou senha inválidos",
                    Response.Status.UNAUTHORIZED
            );
        }

        String token = jwtService.gerarToken(usuario);

        return new AuthResponseDTO(token, "Bearer");
    }
}