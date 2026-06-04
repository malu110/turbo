package br.unitins.tp1.repository;

import br.unitins.tp1.model.Produto;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.List;

@ApplicationScoped
public class ProdutoRepository implements PanacheRepository<Produto> {

    public List<Produto> findByNome(String nome) {
        return list("lower(nome) like lower(?1)", "%" + nome + "%");
    }
}