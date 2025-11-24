package DTO;

import models.Reembolso;

public class ReembolsoDTO {
    private Long id;
    private String motivo;
    private Long pedido_id;

    public ReembolsoDTO(Long id, String motivo, Long pedido_id) {
        this.id = id;
        this.motivo = motivo;
        this.pedido_id = pedido_id;
    }

    public ReembolsoDTO(){};

    public Reembolso toModel(){
        return new Reembolso(id==null?0:id, motivo, pedido_id);
    }

    public ReembolsoDTO fromModel(Reembolso reembolso){
        return new ReembolsoDTO(reembolso.getId()==null?0:reembolso.getId(), reembolso.getMotivo(), reembolso.getPedido_id());
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public Long getPedido_id() {
        return pedido_id;
    }

    public void setPedido_id(Long pedido_id) {
        this.pedido_id = pedido_id;
    }
}
