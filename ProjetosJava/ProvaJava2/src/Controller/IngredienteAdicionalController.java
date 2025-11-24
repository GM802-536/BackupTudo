package Controller;

import DAO.IngredienteAdicionalDAO;
import DAO.IngredienteEscolhaDAO;
import DTO.IngredienteAdicionalDTO;
import DTO.IngredienteEscolhaDTO;
import implementsDAO.IngredienteAdcionalImplementsDAO;

import java.util.List;

public class IngredienteAdicionalController {
    IngredienteAdicionalDAO dao;

    public IngredienteAdicionalController(){
        dao = new IngredienteAdcionalImplementsDAO();
    }

    public void save(IngredienteAdicionalDTO ingredienteAdicionalDTO){
        dao.save(ingredienteAdicionalDTO.toModel());
    }

    public void update(IngredienteAdicionalDTO ingredienteAdicionalDTO){
        dao.update(ingredienteAdicionalDTO.toModel());
    }

    public void delete(IngredienteAdicionalDTO ingredienteAdicionalDTO){
        dao.delete(ingredienteAdicionalDTO.getId());
    }

    public List<IngredienteAdicionalDTO> readAll(){
        return dao.readAll().stream()
                .map(i -> new IngredienteAdicionalDTO().fromModel(i))
                .toList();
    }
}
