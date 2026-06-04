package br.unitins.tp1.service;

import br.unitins.tp1.dto.TipoTurboDTO;
import br.unitins.tp1.model.TipoTurbo;
import br.unitins.tp1.repository.TipoTurboRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.util.List;

@ApplicationScoped
public class TipoTurboService {

    @Inject
    TipoTurboRepository repository;

    public List<TipoTurbo> listar(String nome) {
        if (nome != null && !nome.isBlank()) {
            return repository.findByNome(nome);
        }
        return repository.listAll();
    }

    public TipoTurbo buscarPorId(Long id) {
        return repository.findById(id);
    }

    @Transactional
    public TipoTurbo criar(TipoTurboDTO dto) {
        TipoTurbo tipoTurbo = new TipoTurbo();
        tipoTurbo.nome = dto.nome;
        tipoTurbo.descricao = dto.descricao;
        repository.persist(tipoTurbo);
        return tipoTurbo;
    }

    @Transactional
    public TipoTurbo atualizar(Long id, TipoTurboDTO dto) {
        TipoTurbo tipoTurbo = repository.findById(id);
        if (tipoTurbo == null) {
            return null;
        }

        tipoTurbo.nome = dto.nome;
        tipoTurbo.descricao = dto.descricao;
        return tipoTurbo;
    }

    @Transactional
    public boolean deletar(Long id) {
        return repository.deleteById(id);
    }
}