package Controller;

import DTO.EntregaDTO;
import implementsDAO.EntregaImplementsDAO;

import java.util.List;

public class EntregaController {
    EntregaImplementsDAO dao = new EntregaImplementsDAO();

    public void save(EntregaDTO entregaDTO){
        if(!validarCampos(entregaDTO)){
            throw new IllegalArgumentException("Campos de entrega faltando");
        }
        dao.save(entregaDTO.toModel());
    }

    public void update(EntregaDTO entregaDTO){
        if(!validarCampos(entregaDTO)){
            throw new IllegalArgumentException("Campos de entrega faltando");
        }
        dao.update(entregaDTO.toModel());
    }

    public void delete(Long id){
        if(id==0 || id==null){
            throw new IllegalArgumentException("Id zero ou nulo ao deletar entrega");
        }
        dao.delete(id);
    }

    public List<EntregaDTO> readAll(){
        return dao.readAll().stream()
                .map(e -> new EntregaDTO().fromModel(e))
                .toList();
    }

    public Boolean validarCampos(EntregaDTO entregaDTO){
        if(entregaDTO.getCliente_id()==null || entregaDTO.getCliente_id()==0 ||
        entregaDTO.getPedido_id() == null || entregaDTO.getPedido_id()==0 ||
        entregaDTO.getTipoEntrega().isBlank()){
            return false;
        }
        return true;
    }
}
