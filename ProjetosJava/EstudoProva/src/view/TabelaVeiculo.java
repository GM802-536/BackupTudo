
package view;

import controller.VeiculoController;
import java.util.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.Veiculo;

public class TabelaVeiculo extends JTable {
    
    public TabelaVeiculo(List<Veiculo> lista){
        super();
        this.attTabela(lista);
    }
    
    public void attTabela(List<Veiculo> lista){
        DefaultTableModel dm = (DefaultTableModel) this.getModel();
        String[] coluna={"id","Nome","Marca","Cor","Km","Valor"};
        Object[][] dados = new Object[lista.size()][coluna.length];
        
        for(int i=0; i<lista.size(); i++){
            dados[i]= new Object[]{
                lista.get(i).getId(),
                lista.get(i).getNome(),
                lista.get(i).getMarca(),
                lista.get(i).getCor(),
                lista.get(i).getKm(),
                lista.get(i).getValor(),
            };     
        }
        dm = new DefaultTableModel(dados, coluna);
        this.setModel(dm);
    }
    
    public void inserir(Veiculo v){
        VeiculoController c = new VeiculoController();
        DefaultTableModel dm = (DefaultTableModel) this.getModel();
        dm.addRow(new Object[]{
                        c.listar().getLast().getId(),
                        v.getNome(),
                        v.getMarca(),
                        v.getCor(),
                        v.getKm(),
                        v.getValor()
                        });
        this.setModel(dm);
    }
    
    public void deletar(int linha){
        DefaultTableModel dm = (DefaultTableModel) this.getModel();
        dm.removeRow(linha);
        this.setModel(dm);
    }
}
