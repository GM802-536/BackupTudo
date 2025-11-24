package DTO;

import models.Cartao;

public class CartaoDTO {
    private Long id;
    private String numero;
    private Integer CVV;
    private Integer tipo;

    public CartaoDTO(Long id, String numero, Integer CVV, Integer tipo) {
        this.id = id;
        this.numero = numero;
        this.CVV = CVV;
        this.tipo = tipo;
    }

    public CartaoDTO(){
    }

    public Cartao toModel(){
        return new Cartao(id==null?0:id, numero, CVV, tipo);
    }

    public CartaoDTO fromModel(Cartao cartao){
        return new CartaoDTO(cartao.getId()==null?0:cartao.getId(), cartao.getNumCartao(), cartao.getCvv(), cartao.getTipo());
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public Integer getCVV() {
        return CVV;
    }

    public void setCVV(Integer CVV) {
        this.CVV = CVV;
    }

    public Integer getTipo() {
        return tipo;
    }

    public void setTipo(Integer tipo) {
        this.tipo = tipo;
    }
}
