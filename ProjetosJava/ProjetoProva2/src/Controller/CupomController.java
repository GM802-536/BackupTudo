package Controller;

import DAO.CupomDAO;
import DTO.CupomDTO;
import implementsDAO.CupomImplementsDAO;
import models.Cupom;

import java.util.List;

public class CupomController {
    CupomDAO dao;

    public CupomController() {
        dao = new CupomImplementsDAO();
    }

    public void save(CupomDTO cupomDTO){
        dao.save(cupomDTO.toModel());
    }

    public void update(CupomDTO cupomDTO){
        dao.update(cupomDTO.toModel());
    }

    public void delete(Long id){
        dao.delete(id);
    }

    public List<CupomDTO> readAll(){
        return dao.readAll().stream()
                .map(c -> new CupomDTO().fromModel(c))
                .toList();
    }
}
