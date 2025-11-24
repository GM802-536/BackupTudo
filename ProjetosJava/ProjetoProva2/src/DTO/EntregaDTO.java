package DTO;

import models.Delivery;
import models.Entrega;
import models.TipoEntrega;


import java.util.ArrayList;
import java.util.List;

public class EntregaDTO {
    private Long id;
    private String tipoEntrega;
    private Long cliente_id;
    private Long pedido_id;
    private List<String> deliveries;

    public EntregaDTO(Long id, String tipoEntrega, Long cliente_id, Long pedido_id, List<Delivery> deliveries) {
        this.id = id;
        this.tipoEntrega = tipoEntrega;
        this.cliente_id = cliente_id;
        this.pedido_id = pedido_id;
    }

    public EntregaDTO() {
        deliveries = new ArrayList<>();
    }

    public Entrega toModel(){
        Entrega entrega = new Entrega();
        entrega.setId(this.id);
        entrega.setTipoEntrega(TipoEntrega.valueOf(this.tipoEntrega));
        entrega.setCliente_id(this.cliente_id);
        entrega.setPedido_id(this.pedido_id);

        return entrega;
    }

    public EntregaDTO fromModel(Entrega entrega){
        return new EntregaDTO(
                entrega.getId(),
                entrega.getTipoEntrega().toString(),
                entrega.getCliente_id(),
                entrega.getPedido_id(),
                null);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTipoEntrega() {
        return tipoEntrega;
    }

    public void setTipoEntrega(String tipoEntrega) {
        this.tipoEntrega = tipoEntrega;
    }

    public Long getCliente_id() {
        return cliente_id;
    }

    public void setCliente_id(Long cliente_id) {
        this.cliente_id = cliente_id;
    }

    public Long getPedido_id() {
        return pedido_id;
    }

    public void setPedido_id(Long pedido_id) {
        this.pedido_id = pedido_id;
    }

    public List<String> getDeliveries() {
        return deliveries;
    }

    public void setDeliveries(List<String> deliveries) {
        this.deliveries = deliveries;
    }
}

