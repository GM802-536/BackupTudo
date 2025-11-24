package Controller;

import DAO.PagamentoDAO;
import DTO.PagamentoDTO;
import implementsDAO.PagamentoImplementsDAO;

import java.util.List;

public class PagamentoController {
    PagamentoDAO dao;

    public PagamentoController() {
        dao = new PagamentoImplementsDAO();
    }

    public void save(PagamentoDTO pagamentoDTO) {
        dao.save(pagamentoDTO.toModel());
    }

    public void update(PagamentoDTO pagamentoDTO) {
        dao.update(pagamentoDTO.toModel());
    }

    public void delete(PagamentoDTO pagamentoDTO) {
        dao.delete(pagamentoDTO.getId());
    }

    public List<PagamentoDTO> readAll(){
        dao.readAll().stream()
                .map(p -> new PagamentoDTO().fromModel(p))
                .toList();
        return null;
    }
}
