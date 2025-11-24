package DTO;

public class DinheiroDTO {
    private Long id;
    private Double valorEntregado;

    public DinheiroDTO(Long id, Double valorEntregado) {
        this.id = id;
        this.valorEntregado = valorEntregado;
    }

    public DinheiroDTO(){

    }

    public models.Dinheiro toModel(){
        return new models.Dinheiro(id==null?0:id, valorEntregado);
    }

    public DinheiroDTO fromModel(models.Dinheiro dinheiro){
        return new DinheiroDTO(dinheiro.getId()==null?0: dinheiro.getId(), dinheiro.getValorEntregado());
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {

    }

    public Double getValorEntregado() {
        return valorEntregado;
    }

    public void setValorEntregado(Double valorEntregado) {
        this.valorEntregado = valorEntregado;
    }
}
