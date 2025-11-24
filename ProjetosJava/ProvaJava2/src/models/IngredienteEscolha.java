/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import java.util.List;

/**
 *
 * @author User
 */
public class IngredienteEscolha {
    private Long id;
    
    private List<IngredienteAdicional> ingredienteAdicional;
    private List<IngredienteRemover> ingredienteRemover;

    public IngredienteEscolha(Long id, List<IngredienteAdicional> ingredienteAdicional, List<IngredienteRemover> ingredienteRemover) {
        this.id = id;
        this.ingredienteAdicional = ingredienteAdicional;
        this.ingredienteRemover = ingredienteRemover;
    }

    public IngredienteEscolha() {

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public List<IngredienteAdicional> getIngredienteAdicional() {
        return ingredienteAdicional;
    }

    public void setIngredienteAdicional(List<IngredienteAdicional> ingredienteAdicional) {
        this.ingredienteAdicional = ingredienteAdicional;
    }

    public List<IngredienteRemover> getIngredienteRemover() {
        return ingredienteRemover;
    }

    public void setIngredienteRemover(List<IngredienteRemover> ingredienteRemover) {
        this.ingredienteRemover = ingredienteRemover;
    }
}
