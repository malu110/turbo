package br.unitins.tp1.repository;

import br.unitins.tp1.model.Fornecedor;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.List;

@ApplicationScoped
public class FornecedorRepository implements PanacheRepository<Fornecedor> {

    public List<Fornecedor> findByRazaoSocial(String razaoSocial) {
        return list("lower(razaoSocial) like lower(?1)", "%" + razaoSocial + "%");
    }
}