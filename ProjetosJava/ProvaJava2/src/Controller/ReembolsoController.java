package Controller;

import DAO.ReembolsoDAO;
import DTO.ReembolsoDTO;
import implementsDAO.ReembolsoImplementsDAO;

import java.util.List;

public class ReembolsoController {
    ReembolsoDAO dao;

    public ReembolsoController() {
        dao = new ReembolsoImplementsDAO();
    }

    public void save(ReembolsoDTO reembolsoDTO){
        dao.save(reembolsoDTO.toModel());
    }

    public void update(ReembolsoDTO reembolsoDTO){
        dao.update(reembolsoDTO.toModel());
    }

    public void delete(Long id){
        dao.delete(id);
    }

    public List<ReembolsoDTO> readAll(){
        return dao.readAll().stream()
                .map(r -> new ReembolsoDTO().fromModel(r))
                .toList();
    }
}
