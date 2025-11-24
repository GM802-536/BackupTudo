package Controller;

import DAO.DinheiroDAO;
import DTO.DinheiroDTO;
import implementsDAO.DinheiroImplementsDAO;

import java.util.List;

public class DinheiroController {
    private DinheiroDAO dao;

    public DinheiroController (){
        dao = new DinheiroImplementsDAO();
    }

    public void save(DinheiroDTO dinheiroDTO) {
        dao.save(dinheiroDTO.toModel());
    }

    public void update(DinheiroDTO dinheiroDTO) {
        dao.update(dinheiroDTO.toModel());
    }

    public void delete(Long id) {
        dao.delete(id);
    }

    public List<DinheiroDTO> readAll() {
        return dao.readAll().stream()
                .map(d -> new DinheiroDTO().fromModel(d))
                .toList();
    }
}
