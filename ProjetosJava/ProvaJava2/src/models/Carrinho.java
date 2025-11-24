/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author User
 */
public class Carrinho {
    private Long id;
    
    private Integer qtd;
    
    private Long produto_id;
    private IngredienteEscolha ingredienteEscolha;

    public Carrinho(Long id, Integer qtd, Long produto_id, IngredienteEscolha ingredienteEscolha) {
        this.id = id;
        this.qtd = qtd;
        this.produto_id = produto_id;
        this.ingredienteEscolha = ingredienteEscolha;
    }

    public Carrinho() {

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getQtd() {
        return qtd;
    }

    public void setQtd(Integer qtd) {
        this.qtd = qtd;
    }

    public Long getProduto_id() {
        return produto_id;
    }

    public void setProduto_id(Long produto_id) {
        this.produto_id = produto_id;
    }

    public IngredienteEscolha getIngredienteEscolha() {
        return ingredienteEscolha;
    }

    public void setIngredienteEscolha(IngredienteEscolha ingredienteEscolha) {
        this.ingredienteEscolha = ingredienteEscolha;
    }

    
    
}
