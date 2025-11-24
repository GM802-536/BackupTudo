package DTO;

import models.Bairro;
import models.Endereco;
import models.TaxaEntrega;

public class EnderecoDTO {
    private Long id;
    private String rua;
    private String cep;
    private Long bairro_id;
    private Double taxaEntrega;

    public EnderecoDTO() {
    }

    public EnderecoDTO(Long id, String rua, String cep, Long bairro_id, Double taxaEntrega) {
        this.id = id;
        this.rua = rua;
        this.cep = cep;
        this.bairro_id = bairro_id;
        this.taxaEntrega = taxaEntrega;
    }

    public Endereco toModel(){
        Endereco endereco  = new Endereco();
        endereco.setId(this.id);
        endereco.setRua(this.rua);
        endereco.setCep(this.cep);
        endereco.setBairro_id(this.bairro_id);

        endereco.setTaxa_entrega(new TaxaEntrega(null, taxaEntrega, id));
        return endereco;
    }

    public EnderecoDTO fromModel(Endereco endereco){
        return new EnderecoDTO(endereco.getId(), endereco.getRua(),
                endereco.getCep(), endereco.getBairro_id(),
                endereco.getTaxa_entrega().getTaxa_entrega());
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

    public Long getBairro_id() {
        return bairro_id;
    }

    public void setBairro_id(Long bairro_id) {
        this.bairro_id = bairro_id;
    }
}
