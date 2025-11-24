package Controller;

import DAO.ProdutoDAO;
import DTO.InterfaceDTO;
import DTO.ProdutoDTO;
import implementsDAO.ProdutoImplementsDAO;

import javax.swing.*;
import java.util.List;

public class ProdutoController extends InterfaceController {
    ProdutoDAO dao;

    public ProdutoController() {
        this.dao = new ProdutoImplementsDAO();
    }

    public void save(InterfaceDTO dto){
        ProdutoDTO produtoDTO = (ProdutoDTO) dto;
        if(!validarCampos(produtoDTO)) {
            JOptionPane.showMessageDialog(null,"Faltando campos do produto");
            return;
        }
        dao.save(produtoDTO.toModel());

    }

    public void update(ProdutoDTO produtoDTO){
        dao.update(produtoDTO.toModel());
    }

    public void delete(ProdutoDTO produtoDTO){
        dao.delete(produtoDTO.getId());
    }

    public List<InterfaceDTO> readAll(){
        return dao.readAll().stream()
                .map(p -> new ProdutoDTO().fromModel(p))
                .map(p -> (InterfaceDTO) p)
                .toList();
    }
    
    public Boolean validarCampos(ProdutoDTO produtoDTO){
        if (produtoDTO == null ) return false;
        if (produtoDTO.getNome().isBlank() || produtoDTO.getValor_unitario()== null) return false;
        return true;
    }
}
