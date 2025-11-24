/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author User
 */
public class Endereco {
    private Long id;
    
    private String rua;
    private String cep;
    private double distancia;
    
    private Long bairro_id;
    private TaxaEntrega taxa_entrega;

    public Endereco() {
        taxa_entrega = new TaxaEntrega();
    }

    public Endereco(Long id, String rua, String cep, double distancia, Long bairro_id, TaxaEntrega taxa_entrega) {
        this.id = id;
        this.rua = rua;
        this.cep = cep;
        this.distancia = distancia;
        this.bairro_id = bairro_id;
        this.taxa_entrega = taxa_entrega==null?(new TaxaEntrega()):taxa_entrega;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRua() {
        return rua;
    }

    public void setRua(String rua) {
        this.rua = rua;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public double getDistancia() {
        return distancia;
    }

    public void setDistancia(double distancia) {
        this.distancia = distancia;
    }

    public Long getBairro_id() {
        return bairro_id;
    }

    public void setBairro_id(Long bairro_id) {
        this.bairro_id = bairro_id;
    }

    public TaxaEntrega getTaxa_entrega() {
        return taxa_entrega;
    }

    public void setTaxa_entrega(TaxaEntrega taxa_entrega) {
        this.taxa_entrega = taxa_entrega;
    }
}
