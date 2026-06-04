package br.unitins.tp1.service;

import br.unitins.tp1.dto.ClienteDTO;
import br.unitins.tp1.model.Cliente;
import br.unitins.tp1.repository.ClienteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.util.List;

@ApplicationScoped
public class ClienteService {

    @Inject
    ClienteRepository repository;

    public List<Cliente> listar(String nome) {
        if (nome != null && !nome.isBlank()) {
            return repository.findByNome(nome);
        }
        return repository.listAll();
    }

    public Cliente buscarPorId(Long id) {
        return repository.findById(id);
    }

    @Transactional
    public Cliente criar(ClienteDTO dto) {
        Cliente cliente = new Cliente();
        cliente.nome = dto.nome;
        cliente.cpf = dto.cpf;
        cliente.email = dto.email;
        cliente.telefone = dto.telefone;
        repository.persist(cliente);
        return cliente;
    }

    @Transactional
    public Cliente atualizar(Long id, ClienteDTO dto) {
        Cliente cliente = repository.findById(id);
        if (cliente == null) {
            return null;
        }

        cliente.nome = dto.nome;
        cliente.cpf = dto.cpf;
        cliente.email = dto.email;
        cliente.telefone = dto.telefone;
        return cliente;
    }

    @Transactional
    public boolean deletar(Long id) {
        return repository.deleteById(id);
    }
}