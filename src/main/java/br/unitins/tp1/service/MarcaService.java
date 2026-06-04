package br.unitins.tp1.service;

import br.unitins.tp1.dto.MarcaDTO;
import br.unitins.tp1.model.Marca;
import br.unitins.tp1.repository.MarcaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.util.List;

@ApplicationScoped
public class MarcaService {

    @Inject
    MarcaRepository repository;

    public List<Marca> listar(String nome) {
        if (nome != null && !nome.isBlank()) {
            return repository.findByNome(nome);
        }
        return repository.listAll();
    }

    public Marca buscarPorId(Long id) {
        return repository.findById(id);
    }

    @Transactional
    public Marca criar(MarcaDTO dto) {
        Marca marca = new Marca();
        marca.nome = dto.nome;
        marca.paisOrigem = dto.paisOrigem;
        repository.persist(marca);
        return marca;
    }

    @Transactional
    public Marca atualizar(Long id, MarcaDTO dto) {
        Marca marca = repository.findById(id);
        if (marca == null) {
            return null;
        }

        marca.nome = dto.nome;
        marca.paisOrigem = dto.paisOrigem;
        return marca;
    }

    @Transactional
    public boolean deletar(Long id) {
        return repository.deleteById(id);
    }
}