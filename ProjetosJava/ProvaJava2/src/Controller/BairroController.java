package Controller;

import DAO.BairroDAO;
import DTO.BairroDTO;
import DTO.InterfaceDTO;
import implementsDAO.BairroImplementsDAO;
import java.sql.SQLException;
import models.Bairro;

import java.util.List;
import javax.swing.JOptionPane;

public class BairroController extends InterfaceController {
    private BairroDAO dao;

    public BairroController(){
        dao = new BairroImplementsDAO();
    }

    public BairroController(BairroDAO dao){
        this.dao = dao;
    }
    
    @Override
    public void save (InterfaceDTO dto){
        BairroDTO bairroDTO = (BairroDTO) dto;
        if (validarCampos(bairroDTO)) {
            if(!alreadyExists(bairroDTO))
                dao.save(bairroDTO.toModel());
            else JOptionPane.showMessageDialog(null, "Bairro ja cadastrado");
        }
        
    }
    
    public Long saveReturnsID (BairroDTO bairroDTO){
        if (!validarCampos(bairroDTO)) {
            return null;
        }
        Long id = findIdByName(bairroDTO);
        if(id!=null){
            System.out.println("Bairro ja cadastrado, id do bairro atribuido ao endereco");
            return id;
        }
        return dao.save(bairroDTO.toModel());
    }

    public void update (BairroDTO bairroDTO){
        if (bairroDTO.getId() == null) {
            throw new IllegalArgumentException("O ID do bairro é obrigatório para atualizar.");
        }
        dao.update(bairroDTO.toModel());
    }

    public void delete (BairroDTO bairroDTO){
        if (bairroDTO.getId() == null) {
            throw new IllegalArgumentException("O ID do bairro é obrigatório para excluir.");
        }
        dao.delete(bairroDTO.toModel().getId());
    }

    public List<InterfaceDTO> readAll(){
        return dao.readAll().stream()
                .map(b -> new BairroDTO().fromModel(b))
                .map(b -> (InterfaceDTO) b)
                .toList();
    }

    public Boolean alreadyExists(BairroDTO bairroDTO){
        List<BairroDTO> bairros = readAll().stream().map(b -> (BairroDTO) b).toList();
        for (BairroDTO bairro : bairros) {
            if (bairro.getNome().equals(bairroDTO.getNome())) {
                return true;
            }
        }
        return false;
    }
    
    public Long findIdByName(BairroDTO bairroDTO){
        List<BairroDTO> bairros = readAll().stream().map(b -> (BairroDTO) b).toList();
        for (BairroDTO bairro : bairros) {
            if (bairro.getNome().equals(bairroDTO.getNome())) {
                return bairro.getId();
            }
        }
        return null;
    }
    
    public String findNameById(Long id){
        List<BairroDTO> bairros = readAll().stream().map(b -> (BairroDTO) b).toList();
        for (BairroDTO bairro : bairros) {
            if (bairro.getId().equals(id)) {
                return bairro.getNome();
            }
        }
        return "";
    }
    
    public Boolean validarCampos(BairroDTO bairroDTO){
        if (bairroDTO == null) return false;
        if (bairroDTO.getNome() == null || bairroDTO.getNome().isEmpty()) {
            JOptionPane.showMessageDialog(null,"O nome do bairro é obrigatório.");
            return false;
        }
        return true;
    }

}
