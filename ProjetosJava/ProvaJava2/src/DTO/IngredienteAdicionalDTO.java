package DTO;

import models.IngredienteAdicional;

public class IngredienteAdicionalDTO {
    private Long id;
    private String nome;
    private Double valor;

    public IngredienteAdicionalDTO(Long id, String nome, Double valor) {
        this.id = id;
        this.nome = nome;
        this.valor = valor;
    }

    public IngredienteAdicionalDTO(){

    }
    public models.IngredienteAdicional toModel(){
        IngredienteAdicional ia = new IngredienteAdicional();
        ia.setId(id);
        ia.setNome(nome);
        ia.setValor(valor);
        return ia;
    }

    public IngredienteAdicionalDTO fromModel(models.IngredienteAdicional ingredienteAdicional){
        return new IngredienteAdicionalDTO(ingredienteAdicional.getId(), ingredienteAdicional.getNome(), ingredienteAdicional.getValor());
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

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }
}
