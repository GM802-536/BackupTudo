package Controller;

import DAO.ClienteDAO;
import DTO.ClienteDTO;
import implementsDAO.ClienteImplementsDAO;

import java.util.List;

public class ClienteController {
    private ClienteImplementsDAO dao;

    public ClienteController() {
        dao = new ClienteImplementsDAO();
    }

    public void save(ClienteDTO clienteDTO) {
        if (!validarCampos(clienteDTO)) {
            throw new IllegalArgumentException("Campos de cliente faltando");
        }
        dao.save(clienteDTO.toModel());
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

    public List<ClienteDTO> readAll() {
        return dao.readAll().stream()
                .map(c -> new ClienteDTO().fromModel(c))
                .toList();
    }

    public List<ClienteDTO> readAllComTelefone(){
        List<ClienteDTO> clientes = readAll();

        TelefoneController telefoneController = new TelefoneController();
        List<String> telefones = telefoneController.readAll().stream().map(t -> t.getNumero()).toList();
        clientes.forEach(c -> c.setTelefones(telefones));
        return clientes;

    }

    public Boolean validarCampos(ClienteDTO clienteDTO) {
        if (clienteDTO.getNome() == null || clienteDTO.getNome().isBlank() || clienteDTO.getNome().isEmpty()){
            return false;
        }
        return true;
    }

}
