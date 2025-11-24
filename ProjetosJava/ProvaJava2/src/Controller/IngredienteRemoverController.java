package Controller;

import DAO.IngredienteRemoverDAO;
import DTO.IngredienteRemoverDTO;
import implementsDAO.IngredienteRemoverImplementsDAO;
import models.IngredienteRemover;

import java.util.List;

public class IngredienteRemoverController {
    private IngredienteRemoverDAO dao;

    public IngredienteRemoverController(){
        dao = new IngredienteRemoverImplementsDAO();
    }

    public void salvar(IngredienteRemoverDTO ingredienteRemoverDTO){
        dao.save(ingredienteRemoverDTO.toModel());
    }
    public void deletar(IngredienteRemoverDTO ingredienteRemoverDTO){
        dao.delete(ingredienteRemoverDTO.getId());
    }

    public void update(IngredienteRemoverDTO ingredienteRemoverDTO){
        dao.update(ingredienteRemoverDTO.toModel());
    }

    public List<IngredienteRemoverDTO> readAll(){
        return dao.readAll().stream()
                .map(ir -> new IngredienteRemoverDTO().fromModel(ir))
                .toList();
    }
}
