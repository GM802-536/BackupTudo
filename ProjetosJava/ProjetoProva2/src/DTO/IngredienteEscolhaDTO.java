package DTO;

import models.IngredienteAdicional;
import models.IngredienteEscolha;
import models.IngredienteRemover;

import java.util.List;

public class IngredienteEscolhaDTO {
    private Long id;
    private List<Long> ingredientesAdicional_id;
    private List<Long> ingredientesRemover_id;

    public IngredienteEscolhaDTO(Long id, List<Long> ingredientesAdicional_id, List<Long> ingredientesRemover_id) {
        this.id = id;
        this.ingredientesAdicional_id = ingredientesAdicional_id;
        this.ingredientesRemover_id = ingredientesRemover_id;
    }

    public IngredienteEscolhaDTO(){

    }

    public IngredienteEscolha toModel(){
        IngredienteEscolha ie = new IngredienteEscolha();
        ie.setId(id);
        ie.setIngredienteAdicional(ingredientesAdicional_id.stream()
                .map(ing -> new IngredienteAdicional(ing, null, null)).toList());
        ie.setIngredienteRemover(ingredientesRemover_id.stream()
                .map(ing -> new IngredienteRemover(ing, null)).toList());
        return ie;
    }

    public IngredienteEscolhaDTO fromModel(IngredienteEscolha ie){
        return new IngredienteEscolhaDTO(ie.getId(),
                ie.getIngredienteAdicional().stream().map(ing -> ing.getId()).toList(),
                ie.getIngredienteRemover().stream().map(ing -> ing.getId()).toList());
    }

    public List<Long> getIngredientesRemover_id() {
        return ingredientesRemover_id;
    }

    public void setIngredientesRemover_id(List<Long> ingredientesRemover_id) {
        this.ingredientesRemover_id = ingredientesRemover_id;
    }

    public List<Long> getIngredientesAdicional_id() {
        return ingredientesAdicional_id;
    }

    public void setIngredientesAdicional_id(List<Long> ingredientesAdicional_id) {
        this.ingredientesAdicional_id = ingredientesAdicional_id;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
