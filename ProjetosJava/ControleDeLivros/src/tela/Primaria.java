/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tela;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


/**
 *
 * @author User
 */
public class Primaria extends JFrame implements ActionListener {
    //componentes
    private JButton botaoADD = new JButton("Adicionar livros");
    private JButton botaoRMV = new JButton("Remover livros");
    private JButton botaoEDT = new JButton("Editar livros");
    
  
    public Primaria(){
        //layout principal
        setTitle("Gerenciamento de Livros");
        setLayout(new FlowLayout());
        setSize(400,300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        //add tabela com ScrollPane
        JScrollPane scrollPane = new JScrollPane (Tabela.addTabela());
        add(scrollPane);
        
        //painel dos botoes
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER));
        painelBotoes.add(botaoADD);
        painelBotoes.add(botaoRMV);
        painelBotoes.add(botaoEDT);
        this.add(painelBotoes, BorderLayout.SOUTH);
        
        //acao dos botoes
        botaoADD.addActionListener(this);
        botaoRMV.addActionListener(this);
        botaoEDT.addActionListener(this);
        
    }
    
    //acao dos botoes
    @Override
    public void actionPerformed(ActionEvent e) {
        //add livro
        if (e.getSource().equals(botaoADD)) {
            new AddLivro().setVisible(true);
            Tabela.atualizarTabela();
        }
        
        //rmv livro
        if (e.getSource().equals(botaoRMV)) {
            int linhaSelecionada = Tabela.getTabela().getSelectedRow();
                if (linhaSelecionada != -1) { 
                    Tabela.removerLinha(linhaSelecionada);
                } else {
                    JOptionPane.showMessageDialog(rootPane, "Selecione uma linha para remover.");
                }
            
        }
        //edt livro
        if (e.getSource().equals(botaoEDT)) {
            int linhaSelecionada = Tabela.getTabela().getSelectedRow();
                if (linhaSelecionada != -1) {       
                    new EdtLivro(Tabela.buscarLivroPorLinha(linhaSelecionada)).setVisible(true);
                    Tabela.atualizarTabela();
                } else {
                    JOptionPane.showMessageDialog(rootPane, "Selecione uma linha para editar.");
                }
            
        }
    }
    
    public static void main(String[] args) {
        Primaria tela = new Primaria();
        tela.setVisible(true);
    }
}
