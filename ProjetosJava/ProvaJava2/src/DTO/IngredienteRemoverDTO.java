package DTO;

import models.IngredienteRemover;

public class IngredienteRemoverDTO {
    private Long id;
    private String nome;

    public IngredienteRemoverDTO(Long id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    public IngredienteRemoverDTO() {

    }

    public IngredienteRemover toModel(){
        return new IngredienteRemover(id, nome);
    }
    public IngredienteRemoverDTO fromModel(IngredienteRemover ingredienteRemover){
        return new IngredienteRemoverDTO(ingredienteRemover.getId(), ingredienteRemover.getNome());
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
}
