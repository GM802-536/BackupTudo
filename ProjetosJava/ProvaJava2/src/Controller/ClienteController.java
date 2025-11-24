package Controller;

import DAO.ClienteDAO;
import DTO.ClienteDTO;
import DTO.InterfaceDTO;
import DTO.TelefoneDTO;
import implementsDAO.ClienteImplementsDAO;
import models.Cliente;
import models.Telefone;

import javax.swing.*;
import java.sql.SQLException;
import java.util.List;

public class ClienteController extends InterfaceController {
    private ClienteImplementsDAO dao;

    public ClienteController() {
        dao = new ClienteImplementsDAO();
    }

    public void save(InterfaceDTO dto) throws SQLException {
        ClienteDTO clienteDTO = (ClienteDTO) dto;
        if (!validarCampos(clienteDTO)) {
            JOptionPane.showMessageDialog(null,"Faltando campos do cliente");
            return;
        }
        else{
            Cliente cliente = clienteDTO.toModel();
            Long id = dao.save(cliente);
            cliente.setId(id); clienteDTO.setId(id);

            if (cliente.getTelefones() != null && !cliente.getTelefones().isEmpty()){
                TelefoneController telefoneController = new TelefoneController();
                for(Telefone telefone : cliente.getTelefones()){
                    telefone.setCliente_id(cliente.getId());
                    telefoneController.save(new TelefoneDTO().fromModel(telefone));
                }

            }
        }

    }

    public void update(ClienteDTO clienteDTO) {
        if(!validarCampos(clienteDTO)){
            throw new IllegalArgumentException("Campos de cliente faltando");
        }
        dao.update(clienteDTO.toModel());
    }

    public void delete(Long id) {
        if(id==0 || id==null){
            throw new IllegalArgumentException("Id zero ou nulo ao deletar cliente");
        }
        dao.delete(id);
    }

    public List<InterfaceDTO> readAll() {
        return dao.readAll().stream()
                .map(c -> {
                    ClienteDTO clienteDTO = new ClienteDTO().fromModel(c);
                    try {
                        clienteDTO.setTelefones(atribuirFone(clienteDTO));
                    } catch (SQLException e) {
                        throw new RuntimeException(e);
                    }
                    return (InterfaceDTO)clienteDTO;})
                .toList();
    }

    public List<String> atribuirFone(ClienteDTO clienteDTO) throws SQLException {
        TelefoneController telefoneController = new TelefoneController();
        List<String> telefones = telefoneController.readByClienteId(clienteDTO.getId()).stream().map(TelefoneDTO::getNumero).toList();
        return telefones;
    }

    public Boolean validarCampos(ClienteDTO clienteDTO) {
        if (clienteDTO == null) return false;
        if (clienteDTO.getNome() == null || clienteDTO.getNome().isBlank() || clienteDTO.getNome().isEmpty() ||
            clienteDTO.getTelefones().isEmpty() || clienteDTO.getTelefones()==null ){
            return false;
        }
        return true;
    }

}
