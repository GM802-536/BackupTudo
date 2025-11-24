package Controller;

import DAO.MetPagamentoDAO;
import DTO.MetPagamentoDTO;
import implementsDAO.MetPagamentoImplementsDAO;

import java.util.List;

public class MetPagamentoController {
    private MetPagamentoDAO dao;

    public MetPagamentoController() {
        dao = new MetPagamentoImplementsDAO();
    }

    public void save(MetPagamentoDTO dto){
        dao.save(dto.toModel());
    }

    public void update(MetPagamentoDTO dto){
        dao.update(dto.toModel());
    }

    public void delete(MetPagamentoDTO dto){
        dao.delete(dto.getId());
    }

    public List<MetPagamentoDTO> readAll(){
        return dao.readAll().stream()
                .map(m -> new MetPagamentoDTO().fromModel(m))
                .toList();
    }
}
