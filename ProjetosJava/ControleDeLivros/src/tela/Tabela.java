/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tela;

import Dados.DadosLivro;

import javax.swing.*;
import java.awt.*;
import javax.swing.table.DefaultTableModel;
import model.Livro;

/**
 *
 * @author User
 */
public class Tabela extends JFrame{
    private static JTable tabela;
    
    public static JTable addTabela(){
        String[][] dados = {
        };
        String[] colunas =DadosLivro.getTitulos();
        tabela = new JTable(dados, colunas);
        return tabela;      

    }
    
        public static DefaultTableModel criarTabela(){
        int qtd = DadosLivro.getnCadastros();  
        String[] vetorTitle = DadosLivro.getTitulos();
        Object[][] dados = new Object[qtd][vetorTitle.length];
        for (int i =0; i<qtd; i++){
            dados[i]=DadosLivro.getDados(i);
        }
        DefaultTableModel dm = new DefaultTableModel (dados, vetorTitle);
        return dm;
    }
        
    public static void atualizarTabela(){
        DefaultTableModel dm = criarTabela();
        tabela.setModel(dm);
    }
    

    
    public static void removerLinha(int linhaSelecionada){
        DefaultTableModel rmv = (DefaultTableModel) tabela.getModel();
        Livro livroRemovido = buscarLivroPorLinha(linhaSelecionada);
        
        rmv.removeRow(linhaSelecionada);
        DadosLivro.remover(livroRemovido);
        tabela.setModel(rmv);
    }
    
    public static Livro buscarLivroPorLinha(int linhaSelecionada){
        DefaultTableModel model = (DefaultTableModel) tabela.getModel();
        
        String autor = (String) model.getValueAt(linhaSelecionada, 0);
        String titulo = (String) model.getValueAt(linhaSelecionada, 1);
        String anoLancamento = (String) model.getValueAt(linhaSelecionada, 2);
        
        Livro livroBusca = new Livro(autor, titulo, anoLancamento);
        return livroBusca;
    }

    public static JTable getTabela() {
        return tabela;
    }

    
    
}
