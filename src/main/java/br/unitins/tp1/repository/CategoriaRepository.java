package br.unitins.tp1.repository;

import br.unitins.tp1.model.Categoria;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.List;

@ApplicationScoped
public class CategoriaRepository implements PanacheRepository<Categoria> {

    public List<Categoria> findByNome(String nome) {
        return list("lower(nome) like lower(?1)", "%" + nome + "%");
    }
}