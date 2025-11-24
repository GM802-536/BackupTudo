package Controller;

import DAO.BairroDAO;
import DTO.BairroDTO;
import implementsDAO.BairroImplementsDAO;
import models.Bairro;

import java.util.List;

public class BairroController {
    private BairroDAO dao;

    public BairroController(){
        dao = new BairroImplementsDAO();
    }

    public BairroController(BairroDAO dao){
        this.dao = dao;
    }

    public Long save (BairroDTO bairroDTO){
        if (bairroDTO.getNome() == null || bairroDTO.getNome().isEmpty()) {
            throw new IllegalArgumentException("O nome do bairro é obrigatório.");
        }
        if(alreadyExists(bairroDTO)){
            throw new IllegalArgumentException("Bairro ja cadastrado");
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

    public List<BairroDTO> readAll(){
        return dao.readAll().stream()
                .map(b -> new BairroDTO().fromModel(b))
                .toList();
    }

    public Boolean alreadyExists(BairroDTO bairroDTO){
        List<BairroDTO> bairros = readAll();
        for (BairroDTO bairro : bairros) {
            if (bairro.getNome().equals(bairroDTO.getNome())) {
                return true;
            }
        }
        return false;
    }
}
