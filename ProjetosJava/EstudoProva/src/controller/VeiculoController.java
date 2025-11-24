
package controller;

import arquivo.Arquivo;
import conexao.ConexaoJDBC;
import java.io.File;
import java.io.IOException;
import java.util.*;
import javax.swing.JOptionPane;
import model.Veiculo;

/**
 *
 * @author User
 */
public class VeiculoController {
    ConexaoJDBC con = new ConexaoJDBC();
    
    public boolean inserir(Veiculo v){
        boolean sucesso=false;
        
        if(v.getNome().isEmpty() || v.getNome().equals("Digite o nome..."))
            JOptionPane.showMessageDialog(null, "Preencha o nome");
        else if(v.getMarca().isEmpty() || v.getMarca().equals("Digite a marca..."))
            JOptionPane.showMessageDialog(null, "Preencha a marca");
        else if(v.getCor().isEmpty() || v.getCor().equals("Digite a cor..."))
            JOptionPane.showMessageDialog(null, "Preencha a cor");
        else if(v.getKm()<0 )
            JOptionPane.showMessageDialog(null, "Preencha o km corretamente");
        else if(v.getValor()<0)
            JOptionPane.showMessageDialog(null, "Preencha o valor corretamente");       
        else sucesso=con.inserir(v);
        
        return sucesso;
              
    }
    
    public List<Veiculo> listar(){
        return con.listar();
    }
    
    public boolean deletar(int id){
        con.deletar(id);
        return false;
    }
    
    public void salvarArquivo(File arquivo, String texto) throws IOException{
        Arquivo.salvar(arquivo, texto);
    }
    
    
    
    public void cadastrarComArquivo(File arquivo) throws IOException{
        String dados = Arquivo.ler(arquivo);
        List<Veiculo> lista = new LinkedList<>();
        Veiculo v = new Veiculo();
        int nSpace=0;
        
        System.out.println(dados);  
        StringBuilder txt = new StringBuilder();
        
        for(int i=0; i<dados.length(); i++){
            char c = dados.charAt(i);
            if(nSpace==0){
                if(c != ' '){
                    txt.append(c);
                }
                else{
                    v.setNome(txt.toString());
                    System.out.println(v.getNome());
                    nSpace++;
                    txt.setLength(0);
                }
            }
            
            else if(nSpace==1){
                if(c != ' '){
                    txt.append(c);
                }
                else{
                    v.setMarca(txt.toString());
                    System.out.println(v.getMarca());
                    nSpace++;
                    txt.setLength(0);
                }
            }
            
            else if(nSpace==2){
                if(c != ' '){
                    txt.append(c);
                }
                else{
                    v.setCor(txt.toString());
                    nSpace++;
                    txt.setLength(0);
                }
            }
            
            else if(nSpace==3){
                if(c != ' '){
                    txt.append(c);
                }
                else{
                    v.setKm(Double.valueOf(txt.toString()));
                    nSpace++;
                    txt.setLength(0);
                }
            }
            
            else if(nSpace==4){
                if(c != '\n'){
                    txt.append(c);
                }
                else{
                    v.setValor(Double.valueOf(txt.toString()));
                    nSpace=0;
                    txt.setLength(0);
                    lista.add(v);
                    v = new Veiculo();
                }
            }       
        }
        
        for(Veiculo x: lista){
            con.inserir(x);
        }
        
    }
}
