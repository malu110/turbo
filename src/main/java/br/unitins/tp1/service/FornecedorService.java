package br.unitins.tp1.service;

import br.unitins.tp1.dto.FornecedorDTO;
import br.unitins.tp1.model.Fornecedor;
import br.unitins.tp1.repository.FornecedorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.util.List;

@ApplicationScoped
public class FornecedorService {

    @Inject
    FornecedorRepository repository;

    public List<Fornecedor> listar(String razaoSocial) {
        if (razaoSocial != null && !razaoSocial.isBlank()) {
            return repository.findByRazaoSocial(razaoSocial);
        }
        return repository.listAll();
    }

    public Fornecedor buscarPorId(Long id) {
        return repository.findById(id);
    }

    @Transactional
    public Fornecedor criar(FornecedorDTO dto) {
        Fornecedor fornecedor = new Fornecedor();
        fornecedor.nome = dto.nome;
        fornecedor.email = dto.email;
        fornecedor.telefone = dto.telefone;
        fornecedor.razaoSocial = dto.razaoSocial;
        fornecedor.cnpj = dto.cnpj;
        repository.persist(fornecedor);
        return fornecedor;
    }

    @Transactional
    public Fornecedor atualizar(Long id, FornecedorDTO dto) {
        Fornecedor fornecedor = repository.findById(id);
        if (fornecedor == null) {
            return null;
        }

        fornecedor.nome = dto.nome;
        fornecedor.email = dto.email;
        fornecedor.telefone = dto.telefone;
        fornecedor.razaoSocial = dto.razaoSocial;
        fornecedor.cnpj = dto.cnpj;
        return fornecedor;
    }

    @Transactional
    public boolean deletar(Long id) {
        return repository.deleteById(id);
    }
}