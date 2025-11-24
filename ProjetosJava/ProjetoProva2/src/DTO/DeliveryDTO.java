package DTO;

import models.Delivery;

public class DeliveryDTO {
    private Long id;
    private Long numero;
    private String complemento;
    private String chaveEntrega;
    private Long endereco_id;

    public DeliveryDTO(Long id, Long numero, String chaveEntrega, Long endereco_id) {
        this.id = id;
        this.numero = numero;
        this.chaveEntrega = chaveEntrega;
        this.endereco_id = endereco_id;
    }

    public DeliveryDTO(){

    }

    public Delivery toModel(){
        return new Delivery(id, chaveEntrega, numero, complemento, endereco_id);
    }

    public DeliveryDTO fromModel(Delivery delivery){
        return new DeliveryDTO(delivery.getId(), delivery.getNumero(), delivery.getChaveEntrega(), delivery.getEndereco_id());
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getNumero() {
        return numero;
    }

    public void setNumero(Long numero) {
        this.numero = numero;
    }

    public String getChaveEntrega() {
        return chaveEntrega;
    }

    public void setChaveEntrega(String chaveEntrega) {
        this.chaveEntrega = chaveEntrega;
    }

    public Long getEndereco_id() {
        return endereco_id;
    }

    public void setEndereco_id(Long endereco_id) {
        this.endereco_id = endereco_id;
    }
}
