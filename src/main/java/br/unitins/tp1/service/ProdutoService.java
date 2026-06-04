package br.unitins.tp1.service;

import br.unitins.tp1.dto.ProdutoDTO;
import br.unitins.tp1.model.Categoria;
import br.unitins.tp1.model.Estoque;
import br.unitins.tp1.model.Fornecedor;
import br.unitins.tp1.model.Marca;
import br.unitins.tp1.model.Produto;
import br.unitins.tp1.model.TipoTurbo;
import br.unitins.tp1.repository.CategoriaRepository;
import br.unitins.tp1.repository.FornecedorRepository;
import br.unitins.tp1.repository.MarcaRepository;
import br.unitins.tp1.repository.ProdutoRepository;
import br.unitins.tp1.repository.TipoTurboRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;
import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class ProdutoService {

    @Inject
    ProdutoRepository repository;

    @Inject
    CategoriaRepository categoriaRepository;

    @Inject
    MarcaRepository marcaRepository;

    @Inject
    TipoTurboRepository tipoTurboRepository;

    @Inject
    FornecedorRepository fornecedorRepository;

    public List<Produto> listar(String nome) {
        if (nome != null && !nome.isBlank()) {
            return repository.findByNome(nome);
        }
        return repository.listAll();
    }

    public Produto buscarPorId(Long id) {
        return repository.findById(id);
    }

    @Transactional
    public Produto criar(ProdutoDTO dto) {
        Produto produto = new Produto();
        preencherProduto(produto, dto);
        repository.persist(produto);
        return produto;
    }

    @Transactional
    public Produto atualizar(Long id, ProdutoDTO dto) {
        Produto produto = repository.findById(id);
        if (produto == null) {
            return null;
        }

        preencherProduto(produto, dto);
        return produto;
    }

    @Transactional
    public boolean deletar(Long id) {
        return repository.deleteById(id);
    }

    private void preencherProduto(Produto produto, ProdutoDTO dto) {
        Categoria categoria = categoriaRepository.findById(dto.categoriaId);
        if (categoria == null) {
            throw new WebApplicationException("Categoria não encontrada", Response.Status.BAD_REQUEST);
        }

        Marca marca = marcaRepository.findById(dto.marcaId);
        if (marca == null) {
            throw new WebApplicationException("Marca não encontrada", Response.Status.BAD_REQUEST);
        }

        TipoTurbo tipoTurbo = tipoTurboRepository.findById(dto.tipoTurboId);
        if (tipoTurbo == null) {
            throw new WebApplicationException("Tipo de turbo não encontrado", Response.Status.BAD_REQUEST);
        }

        List<Fornecedor> fornecedores = new ArrayList<>();
        for (Long fornecedorId : dto.fornecedoresIds) {
            Fornecedor fornecedor = fornecedorRepository.findById(fornecedorId);
            if (fornecedor == null) {
                throw new WebApplicationException("Fornecedor não encontrado: " + fornecedorId, Response.Status.BAD_REQUEST);
            }
            fornecedores.add(fornecedor);
        }

        if (dto.estoque.quantidadeAtual < dto.estoque.quantidadeMinima) {
            throw new WebApplicationException(
                "Quantidade atual não pode ser menor que a quantidade mínima",
                Response.Status.BAD_REQUEST
            );
        }

        Estoque estoque = produto.estoque != null ? produto.estoque : new Estoque();
        estoque.quantidadeAtual = dto.estoque.quantidadeAtual;
        estoque.quantidadeMinima = dto.estoque.quantidadeMinima;
        estoque.localizacao = dto.estoque.localizacao;

        produto.nome = dto.nome;
        produto.descricao = dto.descricao;
        produto.preco = dto.preco;
        produto.pesoGramas = dto.pesoGramas;
        produto.ativo = dto.ativo;
        produto.status = dto.status;
        produto.categoria = categoria;
        produto.marca = marca;
        produto.tipoTurbo = tipoTurbo;
        produto.fornecedores = fornecedores;
        produto.estoque = estoque;
    }
}