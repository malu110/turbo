package br.unitins.tp1.model;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import java.util.List;

@Entity
public class Fornecedor extends Pessoa {

    public String razaoSocial;
    public String cnpj;

    @ManyToMany(mappedBy = "fornecedores")
    public List<Produto> produtos;
}