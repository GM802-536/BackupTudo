package Controller;

import DAO.CartaoDAO;
import DTO.CartaoDTO;
import implementsDAO.CartaoImplementsDAO;

public class CartaoController {
    CartaoDAO dao;

    public CartaoController() {
        dao = new CartaoImplementsDAO();
    }

    public void save(CartaoDTO cartaoDTO){
        dao.save(cartaoDTO.toModel());
    }

    public void update(CartaoDTO cartaoDTO){
        dao.update(cartaoDTO.toModel());
    }

    public void delete(Long id){
        dao.delete(id);
    }

    public void readAll(){
        dao.readAll();
    }
}
