package DTO;

import models.TaxaEntrega;

public class TaxaEntregaDTO {
    private Long id;
    private Double taxa;
    private Long endereco_id;

    public TaxaEntregaDTO(Long id, Double taxaEntrega , Long endereco_id) {
        this.id = id;
        this.taxa = taxa;
        this.endereco_id = endereco_id;
    }

    public TaxaEntregaDTO(){
    }

    public TaxaEntrega toModel(){
        return new TaxaEntrega(id, taxa, endereco_id);
    }

    public TaxaEntregaDTO fromModel(models.TaxaEntrega taxaEntrega){
        return new TaxaEntregaDTO(taxaEntrega.getId(),
                taxaEntrega.getTaxa_entrega(), taxaEntrega.getEndereco_id());
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getTaxa() {
        return taxa;
    }

    public void setTaxa(Double taxa) {
        this.taxa = taxa;
    }

    public Long getEndereco_id() {
        return endereco_id;
    }

    public void setEndereco_id(Long endereco_id) {
        this.endereco_id = endereco_id;
    }
}
