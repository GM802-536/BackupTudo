/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import java.util.ArrayList;
import java.util.List;

public class Entrega {
    private Long id;
    

    private TipoEntrega tipoEntrega; //0-Retirada | 1- Delivery
    
    private Long cliente_id;
    private Long pedido_id;
    private Long statusPedidoId;
    
    private List<Delivery> deliveries;

    public Entrega() {
        deliveries = new ArrayList<>();
    }

    public Long getId() {
        return id;
    }

    public Entrega(Long id, TipoEntrega tipoEntrega, Long cliente_id, Long pedido_id, Long statusPedidoId, List<Delivery> delivery) {
        this.id = id;
        this.tipoEntrega = tipoEntrega;
        this.cliente_id = cliente_id;
        this.pedido_id = pedido_id;
        this.statusPedidoId = statusPedidoId;
        this.deliveries = delivery;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public TipoEntrega getTipoEntrega() {
        return tipoEntrega;
    }

    public void setTipoEntrega(TipoEntrega tipoEntrega) {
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

    public Long getStatusPedidoId() {
        return statusPedidoId;
    }

    public void setStatusPedidoId(Long statusPedidoId) {
        this.statusPedidoId = statusPedidoId;
    }

    public List<Delivery> getDeliveries() {
        return deliveries;
    }

    public void setDeliveries(List<Delivery> deliveries) {
        this.deliveries = deliveries;
    }
}
