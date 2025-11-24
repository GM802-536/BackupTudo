package controller;

import conexoes.VeiculoDAO;
import model.Veiculo;
import java.util.List;

public class VeiculoController {

    private VeiculoDAO dao;

    public VeiculoController() {
        dao = new VeiculoDAO();
    }

    public boolean cadastrarVeiculo(String nome, String marca, String cor, double km, double valor) {
        if (nome.isEmpty() || marca.isEmpty()) {
            return false;
        }
        Veiculo v = new Veiculo(nome, marca, cor, km, valor);
        return dao.inserirVeiculo(v);
    }
    
    public Veiculo getUltimoVeiculo() {
        return dao.getUltimoVeiculo();
    }
    
    public List<Veiculo> listarVeiculos() {
        return dao.getTodosVeiculos();
    }
}
