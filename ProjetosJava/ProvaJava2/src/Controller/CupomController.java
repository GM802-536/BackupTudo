package Controller;

import DAO.CupomDAO;
import DTO.CupomDTO;
import DTO.InterfaceDTO;
import implementsDAO.CupomImplementsDAO;
import models.Cupom;

import javax.swing.*;
import java.util.List;

public class CupomController extends InterfaceController {
    CupomDAO dao;

    public CupomController() {
        dao = new CupomImplementsDAO();
    }

    public void save(InterfaceDTO dto){

        CupomDTO cupomDTO = (CupomDTO) dto;
        if(!validarCampos(cupomDTO)) {
            JOptionPane.showMessageDialog(null,"Faltando campos do cupom");
            return;
        }
        dao.save(cupomDTO.toModel());
    }

    public void update(CupomDTO cupomDTO){
        dao.update(cupomDTO.toModel());
    }

    public void delete(Long id){
        dao.delete(id);
    }

    public List<InterfaceDTO> readAll(){
        return dao.readAll().stream()
                .map(c -> new CupomDTO().fromModel(c))
                .map(c -> (InterfaceDTO) c)
                .toList();
    }

    public Boolean validarCampos(CupomDTO cupomDTO){
        if(cupomDTO==null) return false;
        if(cupomDTO.getValor_cupom().toString().isBlank() || cupomDTO.getValor_cupom()<0 ||
            cupomDTO.getCodigo().isBlank() || cupomDTO.getValidade().toString().isBlank()) return false;
        return true;
    }
}
