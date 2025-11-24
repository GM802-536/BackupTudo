package Controller;

import DTO.BairroDTO;
import DTO.EnderecoDTO;
import DTO.InterfaceDTO;
import implementsDAO.EnderecoImplementsDAO;

import java.util.List;
import javax.swing.JOptionPane;

public class EnderecoController extends InterfaceController {
    private EnderecoImplementsDAO dao = new EnderecoImplementsDAO();

    public EnderecoController(){
        dao = new EnderecoImplementsDAO();
    }
    
    @Override
    public void save(InterfaceDTO dto) {
        EnderecoDTO enderecoDTO = (EnderecoDTO) dto;
        if(validarCampos((EnderecoDTO) dto)){
            BairroDTO bairroDTO = new BairroDTO(null, enderecoDTO.getBairro_nome());
            BairroController bc = new BairroController();
            Long idbairro = bc.saveReturnsID(bairroDTO);
            if(idbairro!=null){
                enderecoDTO.setBairro_id(idbairro);
                dao.save(enderecoDTO.toModel());
            }
        }  
    }

    public void update(EnderecoDTO enderecoDTO) {
        dao.update(enderecoDTO.toModel());
    }

    public void delete(EnderecoDTO enderecoDTO) {
        dao.delete(enderecoDTO.getId());
    }

    public List<InterfaceDTO> readAll(){
        return dao.readAll().stream()
                .map(e -> {
                    EnderecoDTO enderecoDTO = new EnderecoDTO().fromModel(e);
                    enderecoDTO.setBairro_nome(new BairroController().findNameById(enderecoDTO.getBairro_id()));
                    return enderecoDTO;})
                .map(e -> (InterfaceDTO) e)
                .toList();
    }
    
    public Boolean validarCampos(EnderecoDTO dto){
        if (dto.getRua().isBlank() || dto.getCep().isBlank() || dto.getBairro_nome().isBlank()){
            JOptionPane.showMessageDialog(null, "Preencha todos os campos");
            return false;
        }
        return true;
    }
}
