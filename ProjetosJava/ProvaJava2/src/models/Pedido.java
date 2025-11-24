/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

/**
 *
 * @author User
 */
public class Pedido {
    private Long id;
    
    private LocalTime hora_pedido;
    private String numero_pedido;
    private LocalDate data_pedido;
    private Long cliente_id;

    private Entrega entrega;
    private StatusPedido statusPedido;
    private Pagamento pagamento;
    private Reembolso reembolso;
    private List<Carrinho> carrinhos = new java.util.ArrayList<>();

    public Pedido(Long id, LocalTime hora_pedido, String numero_pedido, LocalDate data_pedido, Long cliente_id, Entrega entrega, StatusPedido statusPedido, Pagamento pagamento, Reembolso reembolso, List<Carrinho> carrinhos) {
        this.id = id;
        this.hora_pedido = hora_pedido;
        this.numero_pedido = numero_pedido;
        this.data_pedido = data_pedido;
        this.cliente_id = cliente_id;
        this.entrega = entrega;
        this.statusPedido = statusPedido;
        this.pagamento = pagamento;
        this.reembolso = reembolso;
        this.carrinhos = carrinhos;
    }

    public Pedido() {

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalTime getHora_pedido() {
        return hora_pedido;
    }

    public void setHora_pedido(LocalTime hora_pedido) {
        this.hora_pedido = hora_pedido;
    }

    public String getNumero_pedido() {
        return numero_pedido;
    }

    public void setNumero_pedido(String numero_pedido) {
        this.numero_pedido = numero_pedido;
    }

    public LocalDate getData_pedido() {
        return data_pedido;
    }

    public void setData_pedido(LocalDate data_pedido) {
        this.data_pedido = data_pedido;
    }

    public Long getCliente_id() {
        return cliente_id;
    }

    public void setCliente_id(Long cliente_id) {
        this.cliente_id = cliente_id;
    }

    public Entrega getEntrega() {
        return entrega;
    }

    public void setEntrega(Entrega entrega) {
        this.entrega = entrega;
    }

    public StatusPedido getStatusPedido() {
        return statusPedido;
    }

    public void setStatusPedido(StatusPedido statusPedido) {
        this.statusPedido = statusPedido;
    }

    public Pagamento getPagamento() {
        return pagamento;
    }

    public void setPagamento(Pagamento pagamento) {
        this.pagamento = pagamento;
    }

    public Reembolso getReembolso() {
        return reembolso;
    }

    public void setReembolso(Reembolso reembolso) {
        this.reembolso = reembolso;
    }

    public List<Carrinho> getCarrinhos() {
        return carrinhos;
    }

    public void setCarrinhos(List<Carrinho> carrinhos) {
        this.carrinhos = carrinhos;
    }
}
