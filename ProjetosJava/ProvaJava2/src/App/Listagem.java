/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package App;

import Controller.InterfaceController;
import DTO.InterfaceDTO;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author User
 */
public class Listagem extends JTable {
    List<InterfaceDTO> lista;
    
    public Listagem(){
        //teste
        String [] colunas = {"Minorias", "Odeio?"};
        Object[][] dados= {{"Pretos?", "Sim"}, {"Asiaticos?", "Apenas uma"}, {"Gordas?", "Sim"}, {"Indios?", "Sim"}, {"Gays?", "Extrememamente"}};
        this.setModel(new DefaultTableModel(dados, colunas));
        
    }
    
    public Listagem(InterfaceController controller, InterfaceDTO dto) throws SQLException {
        String [] colunas;
        Object[][] dados;
        lista = controller.readAll();
        colunas = dto.getColunas();
        dados = new Object[lista.size()][colunas.length];
        for(int i=0;i<lista.size();i++){
            dados[i] = lista.get(i).getDados();
        }
        DefaultTableModel model = new DefaultTableModel(dados, colunas);
        this.setModel(model);
        
    }
}
