package DTO;

import models.Cartao;

public class CartaoDTO extends InterfaceDTO {
    private Long id;
    private String numero;
    private Integer CVV;
    private String tipo;

    public CartaoDTO(Long id, String numero, Integer CVV, String tipo) {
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

    public static CartaoDTO fromModel(Cartao cartao){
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

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    @Override
    public String[] getColunas() {
        return new String[]{"ID", "numero", "cvv", "tipo"};
    }

    @Override
    public Object[] getDados() {
        return new Object[]{id, numero, CVV, tipo};
    }
}
