package Controller;

import DAO.CartaoDAO;
import DTO.CartaoDTO;
import DTO.InterfaceDTO;
import implementsDAO.CartaoImplementsDAO;

import javax.swing.*;
import java.util.List;

public class CartaoController extends InterfaceController {
    CartaoDAO dao;

    public CartaoController() {
        dao = new CartaoImplementsDAO();
    }

    public void save(InterfaceDTO dto){
        CartaoDTO cartaoDTO = (CartaoDTO)dto;
        if(!validarCampos(cartaoDTO)) {
            JOptionPane.showMessageDialog(null, "Campos faltando ou invalidos");
            return;
        }
        dao.save(cartaoDTO.toModel());
    }

    public void update(CartaoDTO cartaoDTO){
        dao.update(cartaoDTO.toModel());
    }

    public void delete(Long id){
        dao.delete(id);
    }

    public List<InterfaceDTO> readAll(){
        return dao.readAll().stream().map(CartaoDTO::fromModel).map(c -> (InterfaceDTO) c)
                .toList();

    }

    public Boolean validarCampos(CartaoDTO cartaoDTO){
        if(cartaoDTO == null) return false;
        if(cartaoDTO.getCVV().toString().isBlank() || cartaoDTO.getNumero().isBlank() || cartaoDTO.getTipo().toString().isBlank()) return false;
        return true;
    }
}
