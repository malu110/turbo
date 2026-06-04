package br.unitins.tp1.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import java.util.List;

@Entity
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    public String nome;
    public String descricao;
    public Double preco;
    public Integer pesoGramas;
    public Boolean ativo;

    @Enumerated(EnumType.STRING)
    public StatusProduto status;

    @ManyToOne
    public Categoria categoria;

    @ManyToOne
    public Marca marca;

    @ManyToOne
    public TipoTurbo tipoTurbo;

    @ManyToMany
    public List<Fornecedor> fornecedores;

    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    public Estoque estoque;

    @OneToMany(mappedBy = "produto", cascade = CascadeType.ALL, orphanRemoval = true)
    public List<Lote> lotes;
}