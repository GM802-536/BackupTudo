package Controller;

import DAO.FuncionarioDAO;
import DTO.FuncionarioDTO;
import DTO.TelefoneDTO;
import implementsDAO.FuncionarioImplementsDAO;
import implementsDAO.TelefoneImplementsDAO;
import models.Funcionario;
import models.Telefone;

import java.sql.SQLException;
import java.util.List;
import java.util.stream.Collectors;

public class FuncionarioController {
    private FuncionarioDAO dao;

    public FuncionarioController(){
        dao = new FuncionarioImplementsDAO();
    }


    public void save(FuncionarioDTO funcionarioDTO) throws SQLException {
        if (funcionarioDTO.getNome() == null || funcionarioDTO.getNome().isEmpty() ||
        funcionarioDTO.getCpf() == null || funcionarioDTO.getCpf().isEmpty() ||
        funcionarioDTO.getRg()==null || funcionarioDTO.getRg().isEmpty()) {
             throw new IllegalArgumentException("Faltando campos do funcionario");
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

    public List<FuncionarioDTO> readAll() throws SQLException {

        return dao.readAll().stream()
                .map(FuncionarioDTO::fromModel)
                .toList();
    }

    public List<FuncionarioDTO> readAllComFone() throws SQLException{
        TelefoneController telefoneController = new TelefoneController();
        List <FuncionarioDTO> funcionariosDTO = readAll();
        for(FuncionarioDTO funcionarioDTO : funcionariosDTO){
            List<String> telefones = telefoneController.readByFuncionarioId(funcionarioDTO.getId()).stream()
                    .map(TelefoneDTO::getNumero)
                    .toList();
            funcionarioDTO.setTelefones(telefones);
        }
        return funcionariosDTO;
    }

}
