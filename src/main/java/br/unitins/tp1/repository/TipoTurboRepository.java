package br.unitins.tp1.repository;

import br.unitins.tp1.model.TipoTurbo;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.List;

@ApplicationScoped
public class TipoTurboRepository implements PanacheRepository<TipoTurbo> {

    public List<TipoTurbo> findByNome(String nome) {
        return list("lower(nome) like lower(?1)", "%" + nome + "%");
    }
}