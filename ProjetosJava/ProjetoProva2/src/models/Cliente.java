/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author User
 */
public class Cliente {
    private Long id;
    
    private String nome;
    
    private List<Telefone> telefones;
    private List<Entrega> entregas;
    private List<Pedido> pedidos;

    public Cliente(Long id, String nome, List<Telefone> telefones, List<Entrega> entregas, List<Pedido> pedidos) {
        this.id = id;
        this.nome = nome;
        this.telefones = telefones;
        this.entregas = entregas;
        this.pedidos = pedidos;
    }

    public Cliente() {
        telefones = new ArrayList<>();
        entregas = new ArrayList<>();
        pedidos = new ArrayList<>();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<Telefone> getTelefones() {
        return telefones;
    }

    public void setTelefones(List<Telefone> telefones) {
        this.telefones = telefones;
    }

    public List<Entrega> getEntregas() {
        return entregas;
    }

    public void setEntregas(List<Entrega> entregas) {
        this.entregas = entregas;
    }

    public List<Pedido> getPedidos() {
        return pedidos;
    }

    public void setPedidos(List<Pedido> pedidos) {
        this.pedidos = pedidos;
    }
}
