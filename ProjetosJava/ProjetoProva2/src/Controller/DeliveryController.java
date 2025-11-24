package Controller;

import DTO.DeliveryDTO;
import implementsDAO.DeliveryImplementsDAO;

import java.util.List;

public class DeliveryController {
    DeliveryImplementsDAO dao;

    public DeliveryController() {
        dao = new DeliveryImplementsDAO();
    }

    public void save(DeliveryDTO deliveryDTO){
        if(!validarCampos(new DeliveryDTO())){

        }
        dao.save(deliveryDTO.toModel());
    }

    public void update(DeliveryDTO deliveryDTO){
        dao.update(deliveryDTO.toModel());
    }

    public void delete(Long id){
        dao.delete(id);
    }

    public List<DeliveryDTO> readAll(Long id){
        return dao.readAll().stream()
                .map(d -> new DeliveryDTO().fromModel(d))
                .toList();
    }

    public Boolean validarCampos(DeliveryDTO deliveryDTO){
        return true;
    }
}
