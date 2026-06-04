package br.unitins.tp1.dto;

import br.unitins.tp1.model.StatusProduto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import java.util.List;

public class ProdutoDTO {

    @NotBlank
    public String nome;

    @NotBlank
    public String descricao;

    @NotNull
    @Positive
    public Double preco;

    @NotNull
    @PositiveOrZero
    public Integer pesoGramas;

    @NotNull
    public Boolean ativo;

    @NotNull
    public StatusProduto status;

    @NotNull
    public Long categoriaId;

    @NotNull
    public Long marcaId;

    @NotNull
    public Long tipoTurboId;

    @NotEmpty
    public List<Long> fornecedoresIds;

    @NotNull
    @Valid
    public EstoqueDTO estoque;
}