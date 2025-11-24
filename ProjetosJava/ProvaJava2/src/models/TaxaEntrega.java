/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;


public class TaxaEntrega {
    private Long id;
    
    private double taxa_entrega;
    private Long endereco_id;

    public TaxaEntrega(Long id, double taxa_entrega, Long endereco_id) {
        this.id = id;
        this.taxa_entrega = taxa_entrega;
        this.endereco_id = endereco_id;
    }

    TaxaEntrega() {
        
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public double getTaxa_entrega() {
        return taxa_entrega;
    }

    public void setTaxa_entrega(double taxa_entrega) {
        this.taxa_entrega = taxa_entrega;
    }

    public Long getEndereco_id() {
        return endereco_id;
    }

    public void setEndereco_id(Long endereco_id) {
        this.endereco_id = endereco_id;
    }
}
