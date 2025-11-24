/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author User
 */
public class MetPagamento {
    private Long id;
    
    private String pix;
    
    private Dinheiro dinheiro;
    private Cartao cartao;
    private Pagamento pagamento;

    public MetPagamento(Long id, String pix, Dinheiro dinheiro, Cartao cartao, Pagamento pagamento) {
        this.id = id;
        this.pix = pix;
        this.dinheiro = dinheiro;
        this.cartao = cartao;
        this.pagamento = pagamento;
    }

    public MetPagamento() {

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPix() {
        return pix;
    }

    public void setPix(String pix) {
        this.pix = pix;
    }

    public Dinheiro getDinheiro() {
        return dinheiro;
    }

    public void setDinheiro(Dinheiro dinheiro) {
        this.dinheiro = dinheiro;
    }

    public Cartao getCartao() {
        return cartao;
    }

    public void setCartao(Cartao cartao) {
        this.cartao = cartao;
    }

    public Pagamento getPagamento() {
        return pagamento;
    }

    public void setPagamento(Pagamento pagamento) {
        this.pagamento = pagamento;
    }
}
