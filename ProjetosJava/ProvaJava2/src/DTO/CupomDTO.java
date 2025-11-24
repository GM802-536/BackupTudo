package DTO;

import models.Cupom;

import java.time.LocalDate;

public class CupomDTO extends InterfaceDTO {
    private Long id;
    private String codigo;
    private Double valor_cupom;
    private LocalDate validade;

    public CupomDTO(Long id, String codigo, Double valor_cupom, LocalDate validade) {
        this.id = id;
        this.codigo = codigo;
        this.valor_cupom = valor_cupom;
        this.validade = validade;
    }

    public CupomDTO(){

    }

    public Cupom toModel(){
        return new Cupom(id==null?0:id, validade, valor_cupom, codigo, null);
    }

    public CupomDTO fromModel(Cupom cupom){
        return new CupomDTO(cupom.getId()==null?0: cupom.getId(), cupom.getCodigo(), cupom.getValorCupom(), cupom.getValidade());
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Double getValor_cupom() {
        return valor_cupom;
    }

    public void setValor_cupom(Double valor_cupom) {
        this.valor_cupom = valor_cupom;
    }

    public LocalDate getValidade() {
        return validade;
    }

    public void setValidade(LocalDate validade) {
        this.validade = validade;
    }

    @Override
    public String[] getColunas() {
        return new String[] {"ID", "valor", "codigo", "validade"};
    }

    @Override
    public Object[] getDados() {
        return new Object[]{id, valor_cupom, codigo, validade};
    }
}
