package Controller;

import DTO.BairroDTO;
import DTO.EnderecoDTO;
import implementsDAO.BairroImplementsDAO;
import implementsDAO.EnderecoImplementsDAO;
import models.Endereco;

import java.util.List;

public class EnderecoController {
    private EnderecoImplementsDAO dao = new EnderecoImplementsDAO();

    public EnderecoController(){
        dao = new EnderecoImplementsDAO();
    }

    public void save(EnderecoDTO enderecoDTO) {
        dao.save(enderecoDTO.toModel());
    }

    public void update(EnderecoDTO enderecoDTO) {
        dao.update(enderecoDTO.toModel());
    }

    public void delete(EnderecoDTO enderecoDTO) {
        dao.delete(enderecoDTO.getId());
    }

    public List<EnderecoDTO> readAll(){
        return dao.readAll().stream()
                .map(e -> new EnderecoDTO().fromModel(e))
                .toList();
    }
}
