/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author User
 */
public class Pagamento {
    private Long id;

    private Long cupom_id;
    private Long pedido_id;
    private Long metPagamento_id;

    public Pagamento(Long id, Long metPagamento_id, Long cupom_id, Long pedido_id) {
        this.id = id;
        this.metPagamento_id = metPagamento_id;
        this.cupom_id = cupom_id;
        this.pedido_id = pedido_id;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getMetPagamento_id() {
        return metPagamento_id;
    }

    public void setMetPagamento_id(Long metPagamento_id) {
        this.metPagamento_id = metPagamento_id;
    }

    public Long getCupom_id() {
        return cupom_id;
    }

    public void setCupom_id(Long cupom_id) {
        this.cupom_id = cupom_id;
    }

    public Long getPedido_id() {
        return pedido_id;
    }

    public void setPedido_id(Long pedido_id) {
        this.pedido_id = pedido_id;
    }
}
