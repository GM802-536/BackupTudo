package Controller;

import DAO.IngredienteEscolhaDAO;
import DTO.IngredienteEscolhaDTO;
import implementsDAO.IngredienteEscolhaImplementsDAO;

import java.util.List;

public class IngredienteEscolhaController {
    private IngredienteEscolhaDAO dao;

    public IngredienteEscolhaController() {
        dao = new IngredienteEscolhaImplementsDAO();
    }

    public void save(IngredienteEscolhaDTO ingredienteEscolhaDTO){
        dao.save(ingredienteEscolhaDTO.toModel());
    }

    public void update(IngredienteEscolhaDTO ingredienteEscolhaDTO){
        dao.update(ingredienteEscolhaDTO.toModel());
    }

    public void delete(IngredienteEscolhaDTO ingredienteEscolhaDTO){
        dao.delete(ingredienteEscolhaDTO.getId());
    }

    public List<IngredienteEscolhaDTO> readAll(){
       return dao.readAll().stream()
                .map(i -> new IngredienteEscolhaDTO().fromModel(i))
                .toList();
    }
}
