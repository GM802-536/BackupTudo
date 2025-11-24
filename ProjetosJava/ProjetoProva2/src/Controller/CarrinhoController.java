package Controller;

import DAO.CarrinhoDAO;
import DTO.CarrinhoDTO;
import implementsDAO.CarrinhoImplementsDAO;

import java.util.List;

public class CarrinhoController {
    private CarrinhoDAO dao;

    public CarrinhoController() {
        dao = new CarrinhoImplementsDAO();
    }

    public void save(CarrinhoDTO carrinhoDTO){
        dao.save(carrinhoDTO.toModel());
    }

    public void update(CarrinhoDTO carrinhoDTO){
        dao.update(carrinhoDTO.toModel());
    }

    public void delete(Long id){
        dao.delete(id);
    }

    public List<CarrinhoDTO> readAll(){
        return dao.readAll().stream()
                .map(c -> new CarrinhoDTO().fromModel(c))
                .toList();
    }
}
