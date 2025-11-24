package Controller;

import DAO.ProdutoDAO;
import DTO.ProdutoDTO;

import java.util.List;

public class ProdutoController {
    ProdutoDAO dao;

    public ProdutoController(ProdutoDAO dao) {
        this.dao = dao;
    }

    public void save(ProdutoDTO produtoDTO){
        dao.save(produtoDTO.toModel());

    }

    public void update(ProdutoDTO produtoDTO){
        dao.update(produtoDTO.toModel());
    }

    public void delete(ProdutoDTO produtoDTO){
        dao.delete(produtoDTO.getId());
    }

    public List<ProdutoDTO> readAll(){
        return dao.readAll().stream()
                .map(p -> new ProdutoDTO().fromModel(p))
                .toList();
    }
}
