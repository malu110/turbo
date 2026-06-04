package br.unitins.tp1.service;

import br.unitins.tp1.dto.UsuarioDTO;
import br.unitins.tp1.model.Usuario;
import br.unitins.tp1.repository.UsuarioRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;

import java.util.List;

@ApplicationScoped
public class UsuarioService {

    @Inject
    UsuarioRepository repository;

    @Inject
    HashService hashService;

    public List<Usuario> listar() {
        return repository.listAll();
    }

    public Usuario buscarPorId(Long id) {
        return repository.findById(id);
    }

    @Transactional
    public Usuario criar(UsuarioDTO dto) {
        if (repository.findByLogin(dto.login).isPresent()) {
            throw new WebApplicationException(
                    "Login já cadastrado",
                    Response.Status.BAD_REQUEST
            );
        }

        Usuario usuario = new Usuario();
        usuario.login = dto.login;
        usuario.senhaHash = hashService.bcrypt(dto.senha);
        usuario.perfil = dto.perfil;

        repository.persist(usuario);
        return usuario;
    }

    @Transactional
    public boolean deletar(Long id) {
        return repository.deleteById(id);
    }
}