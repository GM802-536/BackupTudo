package Controller;

import DAO.TaxaEntregaDAO;
import DTO.TaxaEntregaDTO;
import implementsDAO.TaxaEntregaImplementsDAO;
import models.TaxaEntrega;

import java.util.List;

public class TaxaEntregaController {
    private TaxaEntregaDAO dao;

    public TaxaEntregaController(){
        dao = new TaxaEntregaImplementsDAO();
    }

    public void save(TaxaEntregaDTO taxaEntregaDTO){
        dao.save(taxaEntregaDTO.toModel());
    }

    public void update(TaxaEntregaDTO taxaEntregaDTO){
        dao.update(taxaEntregaDTO.toModel());
    }

    public void delete(Long id){
        dao.delete(id);
    }

    public List<TaxaEntregaDTO> readlAll(){
        return dao.readAll().stream()
                .map(te -> new TaxaEntregaDTO().fromModel(te))
                .toList();
    }
}
