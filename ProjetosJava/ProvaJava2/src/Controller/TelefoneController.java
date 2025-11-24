package Controller;

import DAO.TelefoneDAO;
import DTO.InterfaceDTO;
import DTO.TelefoneDTO;
import implementsDAO.TelefoneImplementsDAO;

import java.sql.SQLException;
import java.util.List;

public class TelefoneController extends InterfaceController {
    private TelefoneDAO dao;

    public TelefoneController()  {
        dao = new TelefoneImplementsDAO();
    }


    public void save(InterfaceDTO dto) throws SQLException {
        TelefoneDTO telefoneDTO = (TelefoneDTO) dto;
        if(validarCampos(telefoneDTO) == false ){
            throw new IllegalArgumentException("Faltando campos do telefone para salvar");
        }
        if (telefoneDTO.getFuncionario_id() == null || telefoneDTO.getFuncionario_id() == 0) {
            dao.saveIdCliente(telefoneDTO.toModel());
        }
        else if(telefoneDTO.getCliente_id()==null || telefoneDTO.getCliente_id()==0) {
            dao.saveIdFuncionario(telefoneDTO.toModel());
        }
    }

    public void update (TelefoneDTO telefoneDTO){
        if (validarCampos(telefoneDTO) == false ){
            throw new IllegalArgumentException("Faltando campos do telefone para atualizar");
        }
        dao.update(telefoneDTO.toModel());
    }

    public void delete (TelefoneDTO telefoneDTO){
        if (validarCampos(telefoneDTO) == false ){
            throw new IllegalArgumentException("Faltando id do telefone para excluir");
        }
        dao.delete(telefoneDTO.toModel().getId());
    }

    public List<InterfaceDTO> readAll() {
        return dao.readAll().stream()
                .map(t -> new TelefoneDTO().fromModel(t))
                .map(t-> (InterfaceDTO)t)
                .toList();
    }

    public List<TelefoneDTO> readByFuncionarioId(Long id) throws SQLException {
        return dao.readByFuncionarioId(id).stream().map(
                telefone -> new TelefoneDTO().fromModel(telefone))
                        .toList();
    }

    public List<TelefoneDTO> readByClienteId(Long id) throws SQLException {
        return dao.readByClienteId(id).stream().map(
                        telefone -> new TelefoneDTO().fromModel(telefone))
                .toList();
    }




    public Boolean validarCampos(TelefoneDTO telefoneDTO) {
        return telefoneDTO.getNumero() != null && !telefoneDTO.getNumero().isEmpty();
}

}
