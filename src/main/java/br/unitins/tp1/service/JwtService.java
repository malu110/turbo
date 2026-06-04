package br.unitins.tp1.service;

import br.unitins.tp1.model.Usuario;
import io.smallrye.jwt.build.Jwt;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.Set;

@ApplicationScoped
public class JwtService {

    private static final long EXPIRACAO_SEGUNDOS = 24 * 3600L;

    public String gerarToken(Usuario usuario) {
        return Jwt.issuer("sga-api")
                .upn(usuario.login)
                .groups(Set.of(usuario.perfil.name()))
                .expiresIn(EXPIRACAO_SEGUNDOS)
                .sign();
    }
}