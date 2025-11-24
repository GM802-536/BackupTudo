/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author User
 */

public class Veiculo {
    private int id;
    private String nome;
    private String marca;
    private String cor;
    private double km;
    private double valor;

    public Veiculo(String nome, String marca, String cor, double km, double valor) {
        this.nome = nome;
        this.marca = marca;
        this.cor = cor;
        this.km = km;
        this.valor = valor;
    }

    public Veiculo(int id, String nome, String marca, String cor, double km, double valor) {
        this(nome, marca, cor, km, valor);
        this.id = id;
    }


    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getMarca() { return marca; }
    public String getCor() { return cor; }
    public double getKm() { return km; }
    public double getValor() { return valor; }

    public void setId(int id) { this.id = id; }
    public void setNome(String nome) { this.nome = nome; }
    public void setMarca(String marca) { this.marca = marca; }
    public void setCor(String cor) { this.cor = cor; }
    public void setKm(double km) { this.km = km; }
    public void setValor(double valor) { this.valor = valor; }
    
    
}

