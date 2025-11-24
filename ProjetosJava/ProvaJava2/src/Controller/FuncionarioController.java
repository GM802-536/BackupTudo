package Controller;

import DAO.FuncionarioDAO;
import DTO.FuncionarioDTO;
import DTO.InterfaceDTO;
import DTO.TelefoneDTO;
import implementsDAO.FuncionarioImplementsDAO;
import models.Funcionario;
import models.Telefone;

import javax.swing.*;
import java.sql.SQLException;
import java.util.List;

public class FuncionarioController extends InterfaceController{
    private FuncionarioDAO dao;

    public FuncionarioController(){
        dao = new FuncionarioImplementsDAO();
    }


    public void save(InterfaceDTO dto) throws SQLException {
        FuncionarioDTO funcionarioDTO = (FuncionarioDTO) dto;
        if (!validarCampos(funcionarioDTO)){
            JOptionPane.showMessageDialog(null,"Faltando campos do funcionario");
            return;
        }
        else {
            Funcionario funcionario = funcionarioDTO.toModel();
            Long id = dao.save(funcionario);
            funcionario.setId(id);

            if (funcionario.getTelefones() != null && !funcionario.getTelefones().isEmpty()){
                TelefoneController telefoneController = new TelefoneController();
                for(Telefone telefone : funcionario.getTelefones()){
                    telefone.setFuncionario_id(id);
                    telefoneController.save(new TelefoneDTO().fromModel(telefone));
                }
            }
        }
    }

    public void update(FuncionarioDTO funcionarioDTO){
        if (funcionarioDTO.getNome() == null || funcionarioDTO.getNome().isEmpty() ||
                funcionarioDTO.getCpf() == null || funcionarioDTO.getCpf().isEmpty() ||
                funcionarioDTO.getRg()==null || funcionarioDTO.getRg().isEmpty()) {
            throw new IllegalArgumentException("Faltando campos do funcionario");
        }
        else {
            dao.update(funcionarioDTO.toModel());
        }
    }

    public void delete(FuncionarioDTO funcionarioDTO){
        if (funcionarioDTO.getId() == null) {
            throw new IllegalArgumentException("Id de funcionario é obrigatório para excluir");
        }
        dao.delete(funcionarioDTO.getId());
    }

    public List<InterfaceDTO> readAll() throws SQLException {

        return dao.readAll().stream()
                .map(f -> {
                    FuncionarioDTO funcionarioDTO = new FuncionarioDTO().fromModel(f);
                    try {
                        funcionarioDTO.setTelefones(atribuirFone(funcionarioDTO));
                    } catch (SQLException e) {
                        throw new RuntimeException(e);
                    }
                    return (InterfaceDTO)funcionarioDTO;
                })
                .toList();
    }

    public List<String> atribuirFone(FuncionarioDTO funcionarioDTO) throws SQLException{
        TelefoneController telefoneController = new TelefoneController();

        List<String> telefones = telefoneController.readByFuncionarioId(funcionarioDTO.getId())
                .stream()
                .map(TelefoneDTO::getNumero)
                .toList();

        return telefones;
    }

    public Boolean validarCampos(FuncionarioDTO funcionarioDTO){
        if (funcionarioDTO == null) return false;
        if (funcionarioDTO.getNome() == null || funcionarioDTO.getNome().isEmpty() ||
                funcionarioDTO.getCpf() == null || funcionarioDTO.getCpf().isEmpty() ||
                funcionarioDTO.getRg()==null || funcionarioDTO.getRg().isEmpty() ||
                funcionarioDTO.getLogin_id() == null ||
                funcionarioDTO.getTelefones() == null || funcionarioDTO.getTelefones().isEmpty() ){
            return false;
        }
        return true;
    }

}
