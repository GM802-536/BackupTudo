package Controller;

import DAO.PedidoDAO;
import DTO.PedidoDTO;
import implementsDAO.PedidoImplementsDAO;

import java.util.List;

public class PedidoController {
    private PedidoDAO dao;

    public PedidoController() {
        dao = new PedidoImplementsDAO();
    }

    public void save(PedidoDTO pedidoDTO){
        dao.save(pedidoDTO.toModel());
    }

    public void delete(PedidoDTO pedidoDTO){
        dao.delete(pedidoDTO.getId());
    }
    public void update(PedidoDTO pedidoDTO){
        dao.update(pedidoDTO.toModel());
    }

    public List<PedidoDTO> readAll(){
        return dao.readAll().stream()
                .map(p -> new PedidoDTO().fromModel(p))
                .toList();
    }
}
