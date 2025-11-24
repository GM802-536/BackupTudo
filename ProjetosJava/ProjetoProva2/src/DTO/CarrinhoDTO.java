package DTO;

import models.Carrinho;
import models.Entrega;
import models.IngredienteEscolha;

public class CarrinhoDTO {
    public Long id;
    public Long produto_id;
    public Integer quantidade;
    public Long ingrediente_id;

    public CarrinhoDTO(Long id, Long produto_id, Integer quantidade, Long ingrediente_id) {
        this.id = id;
        this.produto_id = produto_id;
        this.quantidade = quantidade;
        this.ingrediente_id = ingrediente_id;
    }
    public CarrinhoDTO(){
    }

    public Carrinho toModel(){
        return new Carrinho(id, quantidade, produto_id,
                new IngredienteEscolha(ingrediente_id, null, null));
    }

    public CarrinhoDTO fromModel(Carrinho carrinho){
        return new CarrinhoDTO(carrinho.getId(), carrinho.getProduto_id(), carrinho.getQtd(),
                carrinho.getIngredienteEscolha().getId());
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getProduto_id() {
        return produto_id;
    }

    public void setProduto_id(Long produto_id) {
        this.produto_id = produto_id;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public Long getIngrediente_id() {
        return ingrediente_id;
    }

    public void setIngrediente_id(Long ingrediente_id) {
        this.ingrediente_id = ingrediente_id;
    }
}
