package br.unitins.tp1.service;

import br.unitins.tp1.dto.CategoriaDTO;
import br.unitins.tp1.model.Categoria;
import br.unitins.tp1.repository.CategoriaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.util.List;

@ApplicationScoped
public class CategoriaService {

    @Inject
    CategoriaRepository repository;

    public List<Categoria> listar(String nome) {
        if (nome != null && !nome.isBlank()) {
            return repository.findByNome(nome);
        }
        return repository.listAll();
    }

    public Categoria buscarPorId(Long id) {
        return repository.findById(id);
    }

    @Transactional
    public Categoria criar(CategoriaDTO dto) {
        Categoria categoria = new Categoria();
        categoria.nome = dto.nome;
        categoria.descricao = dto.descricao;
        categoria.ativo = dto.ativo;
        repository.persist(categoria);
        return categoria;
    }

    @Transactional
    public Categoria atualizar(Long id, CategoriaDTO dto) {
        Categoria categoria = repository.findById(id);
        if (categoria == null) {
            return null;
        }

        categoria.nome = dto.nome;
        categoria.descricao = dto.descricao;
        categoria.ativo = dto.ativo;
        return categoria;
    }

    @Transactional
    public boolean deletar(Long id) {
        return repository.deleteById(id);
    }
}