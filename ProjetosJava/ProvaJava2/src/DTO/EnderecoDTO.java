package DTO;

import models.Bairro;
import models.Endereco;
import models.TaxaEntrega;

public class EnderecoDTO extends InterfaceDTO {
    private Long id;
    private String rua;
    private String cep;
    private Long bairro_id;
    private String bairro_nome;
    private Double taxaEntrega;

    public EnderecoDTO() {
    }

    public EnderecoDTO(Long id, String rua, String cep, Long bairro_id, String bairro_nome, Double taxaEntrega) {
        this.id = id;
        this.rua = rua;
        this.cep = cep;
        this.bairro_id = bairro_id;
        this.bairro_nome = bairro_nome;
        this.taxaEntrega = taxaEntrega;
    }


    
    public Endereco toModel(){
        Endereco endereco  = new Endereco();
        endereco.setId(this.id==null?0:this.id);
        endereco.setRua(this.rua);
        endereco.setCep(this.cep);
        endereco.setBairro_id(this.bairro_id==null?0:this.bairro_id);

        endereco.setTaxa_entrega(new TaxaEntrega(null, taxaEntrega==null?0:taxaEntrega, id));
        return endereco;
    }

    public EnderecoDTO fromModel(Endereco endereco){
        return new EnderecoDTO(endereco.getId(), endereco.getRua(),
                endereco.getCep(), endereco.getBairro_id(), null,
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

    public String getBairro_nome() {
        return bairro_nome;
    }

    public void setBairro_nome(String bairro_nome) {
        this.bairro_nome = bairro_nome;
    }

    public Double getTaxaEntrega() {
        return taxaEntrega;
    }

    public void setTaxaEntrega(Double taxaEntrega) {
        this.taxaEntrega = taxaEntrega;
    }


    @Override
    public String[] getColunas() {
        return new String[]{"ID", "Rua", "Cep", "Bairro"} ;
    }

    @Override
    public Object[] getDados() {
        return new Object[]{id, rua, cep, bairro_nome};
    }
}
